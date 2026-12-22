package mx.angelDL_.ghostly.api;

import java.util.Collection;

@Stable
public interface GhostlyClient {
    String getOwner();
    TeamService teams();                            // crear, editar y borrar sus equipos
    Batch batch();                                  // varias operaciones como una sola
    Extensions extensions();                        // condiciones y membresías propias
    Collection<GhostlyTeam> ownedTeams();
    void releaseAll();                              // borra los equipos no persistentes de este dueño
}
