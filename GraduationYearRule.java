
public class GraduationYearRule extends EligibilityRule {

    public GraduationYearRule() {
        super("Graduation Year");
    }

    @Override
    public boolean evaluate(Candidate candidate, Job job) {
        return candidate.getGraduationYear() == job.getRequiredGraduationYear();
    }
}
