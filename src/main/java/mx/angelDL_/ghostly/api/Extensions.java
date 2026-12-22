package mx.angelDL_.ghostly.api;

@Stable
public interface Extensions {
    void registerCondition(ConditionEvaluator evaluator);
    void unregisterCondition(String conditionId);
    void registerMembershipProvider(String key, MembershipProvider provider);
    void unregisterMembershipProvider(String key);
    void unregisterAll();
}
