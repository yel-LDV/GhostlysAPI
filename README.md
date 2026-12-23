# Ghostly API

API Java para que otros plugins de Bukkit/Spigot integren equipos, reglas de visibilidad,
vanish, almacenamiento y actores virtuales de replay con Ghostly. Es una **librería de
integración**, no una API HTTP ni un plugin que funcione por sí solo: el plugin Ghostly debe
estar instalado y proporcionar la implementación en el servidor.

Repositorio oficial: [github.com/yel-LDV/GhostlysAPI](https://github.com/yel-LDV/GhostlysAPI).

## Capturas

Estas imágenes muestran el aspecto translúcido del resultado `GHOST` en el cliente.

**Figura translúcida con la etiqueta del jugador visible.**

![Figura translúcida con la etiqueta del jugador visible](imgs/Captura%20de%20pantalla_20261221_044416.png)

**Un jugador visible junto a una figura renderizada de forma translúcida.**

![Un jugador visible junto a una figura translúcida](imgs/Captura%20de%20pantalla_20261221_044431.png)

**Dos figuras translúcidas visibles al mismo tiempo.**

![Dos figuras translúcidas con el entorno visible a través de sus modelos](imgs/Captura%20de%20pantalla_20261221_044444.png)

## Requisitos y compilación

- JDK 17 o superior para ejecutar Gradle; el Gradle Wrapper fija la versión 8.12.
- El JAR se compila con compatibilidad de bytecode Java 8.
- La API de Spigot se resuelve desde el repositorio oficial de snapshots; por defecto se usa
  `1.8.8-R0.1-SNAPSHOT`.

```bash
./gradlew build
```

El artefacto se genera en `build/libs/ghostly-api-0.1.0-SNAPSHOT.jar`. Para compilar con otra
versión de Spigot o cambiar la versión del artefacto:

```bash
./gradlew build -PspigotLegacyVersion=1.8.8-R0.1-SNAPSHOT -Pversion=1.2.0
```

El workflow de GitHub Actions compila en cada push y pull request. Después de cada push a la
rama predeterminada, si la compilación termina correctamente, publica automáticamente un
Release con un tag `v0.1.<número-de-ejecución>` y adjunta el JAR compilado
(`ghostly-api-0.1.<número-de-ejecución>.jar`). Puedes descargar una versión concreta desde
**Releases** y usar ese JAR como dependencia de compilación.

## Añadir la API a un plugin

La forma recomendada es resolver la API desde JitPack. Añade el repositorio y la dependencia
de compilación usando una versión que exista como tag; el workflow crea tags `v0.1.<n>` al
compilar correctamente la rama predeterminada:

```groovy
repositories {
    maven { url = 'https://jitpack.io' }
}

dependencies {
    compileOnly 'com.github.yel-LDV:GhostlysAPI:v0.1.123'
}
```

Reemplaza `123` por el número de ejecución de una versión publicada. JitPack compilará el tag
la primera vez que se solicite. También puedes descargar el JAR desde **Releases** y usarlo
localmente con `compileOnly files('libs/ghostly-api-<version>.jar')`.

Configura también la dependencia de tu plugin respecto al plugin que implementa Ghostly
(`depend` si es obligatorio o `softdepend` si es opcional; usa el nombre exacto de su
`plugin.yml`). **No incluyas ni reubiques estas clases dentro de tu JAR**: Ghostly debe ser
quien las proporcione en ejecución. La API usa tipos de Bukkit en sus eventos, por lo que tu
proyecto también debe compilar contra la API de Bukkit/Spigot correspondiente a tu servidor.

## Acceso inicial

Obtén el punto de entrada después de que Ghostly esté cargado. `get()` lanza
`IllegalStateException` si el plugin todavía no está disponible; compruébalo antes si la
integración es opcional.

```java
import mx.angelDL_.ghostly.api.GhostlyApi;

if (GhostlyApi.isAvailable()) {
    GhostlyApi api = GhostlyApi.get();
    String pluginVersion = api.getVersion();
    int apiLevel = api.getApiLevel();
}
```

`GhostlyApi` da acceso a `client(owner)`, `teams()`, `vanish()`, `visibility()`,
`replayActors()`, `attributes()` y `storage()`. `reload()` vuelve a cargar la configuración
JSON de Ghostly. Usa un identificador estable para `owner` al crear un cliente: ese cliente
delimita las escrituras y los equipos propios del plugin consumidor.

## Equipos

### Crear y administrar

`TeamSpec` es inmutable y se construye con `TeamSpec.builder()`. Esta muestra crea un equipo
persistente de red cuya membresía se determina por permiso:

```java
import mx.angelDL_.ghostly.api.GhostlyApi;
import mx.angelDL_.ghostly.api.GhostlyClient;
import mx.angelDL_.ghostly.api.GhostlyTeam;
import mx.angelDL_.ghostly.api.TeamScope;
import mx.angelDL_.ghostly.api.TeamSpec;
import mx.angelDL_.ghostly.api.WriteResult;

GhostlyClient client = GhostlyApi.get().client("mi-plugin");
TeamSpec spec = TeamSpec.builder()
        .key("moderadores")
        .membershipPermission("ghostly.moderator")
        .priority(10)
        .persistent(true)
        .scope(TeamScope.NETWORK)
        .build();

WriteResult<GhostlyTeam> result = client.teams().create(spec);
GhostlyTeam team = result.value(); // El cambio ya está aplicado en memoria.
result.persisted().exceptionally(error -> {
    // Manejar un fallo al persistir.
    return null;
});
```

`MembershipMode` ofrece `STATIC`, `PERMISSION` y `PROVIDER`. En modo `STATIC` se necesitan
al menos dos UUID de miembros; los modos de permiso y proveedor no tienen ese requisito.
Las claves son opcionales y, si se definen, deben cumplir `[a-z0-9_-]{1,32}`. La prioridad
no puede ser negativa; `0` es normal y los valores `1` o superiores participan en los
niveles de staff/owner. Por defecto, un equipo no es persistente, su scope es `LOCAL`, no
tiene expiración ni bloqueo. Los tiempos de expiración son milisegundos desde epoch; `0`
significa que no expira.

El `Builder` permite configurar `id(UUID)`, `key(String)`, `members(UUID...)` o
`members(Collection<UUID>)`, `membershipPermission(String)`,
`membershipProvider(MembershipProvider)`, `priority(int)`, `rule(VisibilityRule)`,
`rules(Collection<VisibilityRule>)`, `persistent(boolean)`, `scope(TeamScope)`,
`metadata(String, String)` o `metadata(Map<String, String>)`, `expiresIn(Duration)`,
`expiresAt(long)` y `locked(boolean)`, y termina con `build()`.

### Consultas

`GhostlyApi.teams()` es de solo lectura y no está limitado a un propietario:

| Método de `TeamQuery` | Resultado |
| --- | --- |
| `get(UUID)` / `getByKey(String)` | Equipo por ID o clave, como `Optional`. |
| `getTeamsOf(UUID)` | Equipos del jugador, por prioridad descendente. |
| `getPrimaryTeamOf(UUID)` | Equipo principal del jugador, como `Optional`. |
| `getOwnerTeam()` | Equipo activo de mayor prioridad (prioridad 1 o superior). |
| `isOwner(UUID)` / `isStaff(UUID)` | Comprueba los roles owner/staff. |
| `isMember(UUID teamId, UUID playerId)` | Comprueba la membresía. |
| `getAll()` / `getByOwner(String)` / `getByPriority(int)` | Colecciones filtradas de equipos. |
| `count()` | Cantidad de equipos. |

`GhostlyTeam` expone `getId()`, `getKey()`, `getMembers()`, `hasMember(UUID)`,
`getPriority()`, `getTier()`, `getRules()`, `getOwner()`, `getScope()`, `isPersistent()`,
`isLocked()`, `getExpiresAt()`, `getVersion()`, `getState()` y `getMetadata()`. Los
miembros se entregan como copia inmutable; la clave puede ser `null` y `getExpiresAt()` es
`0` cuando no existe expiración.

### Escrituras y lotes

`client.teams()` devuelve `TeamService`, con estas operaciones que devuelven un
`WriteResult` salvo que se indique lo contrario:

- `create(TeamSpec)` crea el equipo y devuelve `WriteResult<GhostlyTeam>`; puede lanzar
  `GhostlyException`.
- `delete(UUID)` devuelve `WriteResult<Boolean>`.
- `addMember(UUID, UUID)`, `addMembers(UUID, Collection<UUID>)`, `removeMember(UUID, UUID)`,
  `removeMembers(UUID, Collection<UUID>)` y `setMembers(UUID, Collection<UUID>)` cambian
  miembros; `setMembers` reemplaza la lista.
- `setPriority(UUID, int)`, `setRules(UUID, List<VisibilityRule>)`,
  `addRule(UUID, int index, VisibilityRule)` y `removeRule(UUID, int index)` cambian
  prioridad o reglas.
- `setPersistent(UUID, boolean)`, `setScope(UUID, TeamScope)`,
  `setMetadata(UUID, String key, String value)`,
  `setExpiration(UUID, long expiresAtMillis)` y `transferOwnership(UUID, String newOwner)`
  cambian las propiedades del equipo.

Todas las escrituras del cliente actúan sobre los equipos de su propietario. El método
`client.batch()` permite encadenar `create`, `delete`, cambios de miembros, `setPriority`,
`setRules`, `setPersistent`, `setScope`, `setMetadata` y `setExpiration`; llama a
`execute()` para aplicar el lote. Para la creación/edición individual y por lotes, el
`WriteResult.value()` contiene el resultado ya aplicado en memoria y `persisted()` devuelve
un `CompletableFuture<Void>` que se completa cuando se persiste. Espera ese future o maneja
su error si necesitas confirmar persistencia. `client.ownedTeams()` consulta los equipos del
cliente y `client.releaseAll()` elimina sus equipos no persistentes.

## Visibilidad

`VisibilityService` evalúa la visibilidad entre un viewer y un target:

- `resolve(viewerId, targetId)` devuelve el resultado efectivo; `GHOST` se muestra
  translúcido. Puede usarse desde cualquier hilo.
- `explain(viewerId, targetId)` calcula la decisión sin caché y explica el motivo.
- `canSee(...)` devuelve `true` para `VISIBLE`, `TAGGED` y `GHOST`; `canSeeArmor(...)`
  aplica la política de armadura.
- `getViewersWhoSee(targetId)` y `getResultsFor(viewerId)` consultan resultados.
- `setOverride(viewerId, targetId, result, duration)` y `clearOverride(...)` administran
  excepciones temporales; `setBypass(playerId, boolean)` / `hasBypass(playerId)` controlan
  bypass y `refresh(playerId)` fuerza el recálculo.

`VisibilityResult` puede ser `VISIBLE`, `TAGGED`, `GHOST`, `HIDDEN` o `VANISHED`;
`isBodyVisible()` es `true` para `VISIBLE`, `TAGGED` y `GHOST`. Una `VisibilityRule` se
crea con `VisibilityRule.of(TeamRelation, VisibilityResult, VisibilityCondition...)` para
una relación de equipo, o `VisibilityRule.global(VisibilityResult, ...)` para una regla
global. Las relaciones son `SAME`, `OTHER` y `NONE`.

Las condiciones predefinidas de `VisibilityCondition` son `ALWAYS`, `BOTH_VANISHED`,
`EITHER_VANISHED`, `VIEWER_IS_OWNER`, `VIEWER_PRIORITY_MIN`, `VIEWER_PRIORITY_MAX`,
`VIEWER_IN_TEAM`, `VIEWER_NOT_IN_TEAM`, `VIEWER_PERMISSION`, `VIEWER_VANISH_MIN`,
`VIEWER_VANISH_MAX`, `TARGET_VANISH_MIN`, `TARGET_VANISH_MAX`, `SAME_WORLD` y
`ATTRIBUTE_EQUALS`. Usa sus fábricas (`always()`, `viewerPermission(node)`,
`viewerPriorityMin(priority)`, `attributeEquals(who, key, value)`, etc.) o
`VisibilityCondition.of(id, ...)` para construirlas. Las condiciones personalizadas se
registran mediante `client.extensions().registerCondition(...)`.

`VisibilityDecision` incluye IDs de viewer y target, resultado, paso y motivo, regla/equipo
coincidente opcionales (`getMatchedRule()` y `getMatchedTeamId()`) y `canSeeArmor()`.

## Vanish, atributos, replay y almacenamiento

- `VanishService`: `getLevel(UUID)`, `isVanished(UUID)`, `getState(UUID)`, `getVanished()`,
  `setLevel(UUID, level, VanishCause)` y su variante con `Duration`, y `toggle(UUID, level)`.
  Nivel `0` significa visible. Una duración positiva hace expirar el nivel; nula, cero o
  negativa lo mantiene hasta quitarlo explícitamente. `VanishState` incluye nivel, causa,
  instante de inicio y expiración. Las causas son `API`, `PLUGIN`, `CONFIG`, `STORAGE`,
  `EXPIRED` y `OTHER`.
- `AttributeService`: `set(playerId, key, value)`, `remove(playerId, key)`,
  `get(playerId, key)` y `getAll(playerId)`. Los valores se copian al snapshot.
- `ReplayActorService`: `register(viewerId, viewerName, entityId, actorName)`,
  `unregister(viewerId, entityId)` y `clearViewer(viewerId)`. Afecta actores virtuales de
  replay para un viewer, no la visibilidad de jugadores reales.
- `StorageInfo`: `getState()`, `getBackend()`, `isRedisAvailable()` y `flush()` para esperar
  a que se vacíe la cola de escritura. Los estados son `REDIS_ACTIVE`, `DEGRADED`,
  `FALLBACK_SQLITE`, `RECOVERING` y `MEMORY_ONLY`.

## Extensiones

`client.extensions()` sirve para registrar/quitar condiciones (`registerCondition`,
`unregisterCondition`) y proveedores de membresía (`registerMembershipProvider(key,
provider)`, `unregisterMembershipProvider(key)`); `unregisterAll()` limpia los registros
del cliente. Implementa `ConditionEvaluator` con `getId()` y
`test(ConditionContext, Map<String, String>)`; el contexto ofrece IDs, equipos, prioridad,
vanish, mundos, atributos, permisos y comprobaciones de equipo del viewer y target.
`MembershipProvider.isMember(UUID)` define si un jugador pertenece a la membresía que
provee el consumidor. Registra estas extensiones al habilitar el plugin y retíralas al
deshabilitarlo.

## Eventos Bukkit

Los eventos están en `mx.angelDL_.ghostly.api.event` y se escuchan con el sistema habitual
de Bukkit (`Listener` y `@EventHandler`). Los eventos previos cancelables son
`TeamPreCreateEvent`, `TeamPreDeleteEvent`, `TeamMemberPreAddEvent`,
`TeamMemberPreRemoveEvent` y `VanishLevelChangeEvent`; el último permite ajustar el nivel
nuevo antes de aplicar el cambio.

| Eventos | Notificación |
| --- | --- |
| `TeamCreateEvent`, `TeamDeleteEvent`, `TeamExpireEvent` | Creación, eliminación o expiración de un equipo. |
| `TeamMemberAddEvent`, `TeamMemberRemoveEvent` | Cambios efectivos de miembros. |
| `TeamPriorityChangeEvent`, `TeamRulesChangeEvent`, `TeamStateChangeEvent` | Cambios en prioridad, reglas o estado. |
| `OwnerTeamChangeEvent` | Cambio del equipo owner (IDs anterior y nuevo). |
| `RemoteTeamChangeEvent` | Cambio remoto (servidor origen, ID del equipo y acción). |
| `VanishLevelChangeEvent` | Cambio de nivel de vanish, causa y nivel anterior/nuevo. |
| `VisibilityChangeEvent` | Cambio de resultado para un viewer y target. |
| `StorageStateChangeEvent`, `StorageErrorEvent` | Cambio de estado o error del backend de almacenamiento. |

Ejemplo de escucha:

```java
import mx.angelDL_.ghostly.api.event.TeamCreateEvent;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

public final class GhostlyListener implements Listener {
    @EventHandler
    public void onTeamCreate(TeamCreateEvent event) {
        Bukkit.getLogger().info("Equipo creado: " + event.getTeamId());
    }
}
```

Registra el listener con el plugin de Bukkit. Los eventos cancelables permiten impedir la
acción mediante `setCancelled(true)`; atiéndelos en el hilo del servidor como otros eventos
Bukkit.

## Errores, valores y estabilidad

`GhostlyException` expone `getReason()` además del mensaje y la causa opcional. Sus motivos
son `INVALID_KEY`, `KEY_TAKEN`, `ID_TAKEN`, `NOT_ENOUGH_MEMBERS`, `NOT_FOUND`, `LOCKED`,
`NOT_OWNER`, `INVALID_PRIORITY`, `INVALID_RULE`, `LIMIT_EXCEEDED` y `EVENT_CANCELLED`.
Maneja la excepción en operaciones inválidas, rechazadas o canceladas.

Las interfaces y modelos públicos marcados `@Stable` son la superficie recomendada; usa
`@Experimental` con precaución y evita clases o miembros `@Internal` (incluido el paquete
`internal`), que no son API de consumidor. `GhostlyApi.getApiLevel()` permite consultar el
nivel de API; aumenta ante cambios incompatibles.

## Inventario de tipos

Todos los tipos públicos se encuentran en `mx.angelDL_.ghostly.api`, salvo los eventos del
subpaquete `event`:

- Entrada y clientes: `GhostlyApi`, `GhostlyClient`, `GhostlyTeam`.
- Equipos: `TeamService`, `TeamQuery`, `TeamSpec`, `Batch`, `WriteResult`.
- Visibilidad y extensiones: `VisibilityService`, `VisibilityResult`, `VisibilityRule`,
  `VisibilityCondition`, `VisibilityDecision`, `TeamRelation`, `ConditionContext`,
  `ConditionEvaluator`, `Extensions`, `MembershipProvider`.
- Vanish, datos y backend: `VanishService`, `VanishState`, `VanishCause`, `AttributeService`,
  `ReplayActorService`, `StorageInfo`, `StorageState`.
- Modelos de equipo: `TeamScope`, `TeamState`, `TeamTier`.
- Soporte: `GhostlyException` y sus motivos `Reason`, `Stable`, `Experimental`, `Internal`.

La referencia autoritativa para firmas y detalles es el código fuente del paquete
`mx.angelDL_.ghostly.api`; este README resume la API pública y su uso práctico.