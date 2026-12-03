import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class EligibilityChecker {

    private final List<EligibilityRule> rules;

    public EligibilityChecker() {
        this(Arrays.asList(
            new PercentageRule(),
            new BacklogRule(),
            new GraduationYearRule()
        ));
    }

    public EligibilityChecker(List<EligibilityRule> rules) {
        this.rules = new ArrayList<>(rules);
    }

    public static class RuleOutcome {

        private final String ruleName;
        private final boolean passed;

        public RuleOutcome(String ruleName, boolean passed) {
            this.ruleName = ruleName;
            this.passed = passed;
        }

        public String getRuleName() {
            return ruleName;
        }

        public boolean isPassed() {
            return passed;
        }
    }

    public static class EligibilityReport {

        private final Candidate candidate;
        private final Job job;
        private final List<RuleOutcome> outcomes;
        private final boolean eligible;

        public EligibilityReport(Candidate candidate, Job job, List<RuleOutcome> outcomes, boolean eligible) {
            this.candidate = candidate;
            this.job = job;
            this.outcomes = outcomes;
            this.eligible = eligible;
        }

        public Candidate getCandidate() {
            return candidate;
        }

        public Job getJob() {
            return job;
        }

        public List<RuleOutcome> getOutcomes() {
            return outcomes;
        }

        public boolean isEligible() {
            return eligible;
        }
    }

    public EligibilityReport checkEligibility(Candidate candidate, Job job) {
        List<RuleOutcome> outcomes = new ArrayList<>();
        boolean allPassed = true;

        for (EligibilityRule rule : rules) {
            boolean passed = rule.evaluate(candidate, job);
            outcomes.add(new RuleOutcome(rule.getRuleName(), passed));
            if (!passed) {
                allPassed = false;
            }
        }

        return new EligibilityReport(candidate, job, outcomes, allPassed);
    }

    public boolean evaluate(Candidate candidate, Job job) {
        EligibilityReport report = checkEligibility(candidate, job);
        for (RuleOutcome outcome : report.getOutcomes()) {
            String status = outcome.isPassed() ? "PASS" : "FAIL";
            System.out.println(outcome.getRuleName() + " : " + status);
        }
        return report.isEligible();
    }
}