
public class SkillRule extends EligibilityRule {

    public SkillRule() {
        super("Skills");
    }

    @Override
    public boolean evaluate(Candidate candidate, Job job) {
        for (String requiredSkill : job.getRequiredSkills()) {
            if (!candidate.hasSkill(requiredSkill)) {
                return false;
            }
        }
        return true;
    }
}
