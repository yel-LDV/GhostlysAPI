package mx.angelDL_.ghostly.api;

import java.util.UUID;

@Stable
public interface MembershipProvider {
    boolean isMember(UUID playerId);
}
