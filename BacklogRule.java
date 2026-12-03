
public class BacklogRule extends EligibilityRule {

    public BacklogRule() {
        super("Backlogs");
    }

    @Override
    public boolean evaluate(Candidate candidate, Job job) {
        return candidate.getBacklogs() <= job.getMaxBacklogs();
    }
}
