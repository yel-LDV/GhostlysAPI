package mx.angelDL_.ghostly.api;

import java.util.concurrent.atomic.AtomicReference;

@Stable
public interface GhostlyApi {
    String getVersion();                            // versión del plugin
    int getApiLevel();                              // sube con cada cambio incompatible

    GhostlyClient client(String owner);             // toda escritura de equipos pasa por aquí
    TeamQuery teams();                              // lectura de equipos
    VanishService vanish();
    VisibilityService visibility();
    ReplayActorService replayActors();
    AttributeService attributes();
    StorageInfo storage();

    /** Recarga la configuración JSON del plugin y aplica los cambios. */
    void reload();

    static boolean isAvailable() {
        return Holder.INSTANCE.get() != null;
    }

    static GhostlyApi get() {                       // lanza IllegalStateException si Ghostly no está cargado
        GhostlyApi api = Holder.INSTANCE.get();
        if (api == null) {
            throw new IllegalStateException("Ghostly no está cargado o aún no ha sido inicializado");
        }
        return api;
    }

    @Internal
    final class Holder {
        static final AtomicReference<GhostlyApi> INSTANCE = new AtomicReference<GhostlyApi>();

        private Holder() {
        }

        @Internal
        public static void register(GhostlyApi api) {
            INSTANCE.set(api);
        }

        @Internal
        public static void unregister(GhostlyApi api) {
            INSTANCE.compareAndSet(api, null);
        }
    }
}
