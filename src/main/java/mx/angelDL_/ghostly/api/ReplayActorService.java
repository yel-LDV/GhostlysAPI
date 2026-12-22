package mx.angelDL_.ghostly.api;

import java.util.UUID;

/**
 * Controls the client-side visibility of virtual player actors shown by replay plugins.
 * Registrations are scoped to one viewer and never change the visibility of a live player.
 */
@Stable
public interface ReplayActorService {

    /** Registers a virtual actor as a translucent ghost for one replay viewer. */
    void register(UUID viewerId, String viewerName, int entityId, String actorName);

    /** Removes a virtual actor registration and restores the viewer's previous team state. */
    void unregister(UUID viewerId, int entityId);

    /** Removes all virtual actors registered for a replay viewer. */
    void clearViewer(UUID viewerId);
}