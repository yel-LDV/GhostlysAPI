package mx.angelDL_.ghostly.api;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

@Stable
public interface AttributeService {
    void set(UUID playerId, String key, String value);                          // se copian al snapshot
    void remove(UUID playerId, String key);
    Optional<String> get(UUID playerId, String key);
    Map<String, String> getAll(UUID playerId);
}
