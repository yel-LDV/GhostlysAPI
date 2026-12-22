package mx.angelDL_.ghostly.api;

import java.util.Map;

@Stable
public interface ConditionEvaluator {
    String getId();                                 // por ejemplo minijuego:misma-arena
    boolean test(ConditionContext ctx, Map<String, String> params);
}
