
public abstract class EligibilityRule {

    private final String ruleName;

    protected EligibilityRule(String ruleName) {
        this.ruleName = ruleName;
    }

    public String getRuleName() {
        return ruleName;
    }

    public abstract boolean evaluate(Candidate candidate, Job job);
}
