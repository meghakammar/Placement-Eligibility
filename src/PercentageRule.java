
public class PercentageRule extends EligibilityRule {

    public PercentageRule() {
        super("Percentage");
    }

    @Override
    public boolean evaluate(Candidate candidate, Job job) {
        return candidate.getPercentage() >= job.getMinPercentage();
    }
}
