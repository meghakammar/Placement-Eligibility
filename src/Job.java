
import java.util.HashSet;
import java.util.Set;

public class Job {

    private final String company;
    private final String role;
    private final double minPercentage;
    private final int maxBacklogs;
    private final int requiredGraduationYear;
    private final Set<String> requiredSkills;

        public Job(String company, String role, double minPercentage, int maxBacklogs, int requiredGraduationYear) {
        this(company, role, minPercentage, maxBacklogs, requiredGraduationYear, null);
    }

    public Job(
            String company,
            String role,
            double minPercentage,
            int maxBacklogs,
            int requiredGraduationYear,
            Set<String> requiredSkills
    ) {
        this.company = company;
        this.role = role;
        this.minPercentage = minPercentage;
        this.maxBacklogs = maxBacklogs;
        this.requiredGraduationYear = requiredGraduationYear;
        this.requiredSkills = new HashSet<>();
        if (requiredSkills != null) {
            for (String skill : requiredSkills) {
                if (skill != null && !skill.trim().isEmpty()) {
                    this.requiredSkills.add(skill.trim().toLowerCase());
                }
            }
        }
    }

    public String getCompany() {
        return company;
    }

    public String getRole() {
        return role;
    }

    public double getMinimumPercentage() {
        return minPercentage;
    }

    public int getMaximumBacklogs() {
        return maxBacklogs;
    }

    public int getRequiredGraduationYear() {
        return requiredGraduationYear;
    }

    public Set<String> getRequiredSkills() {
        return new HashSet<>(requiredSkills);
    }

    public double getMinPercentage() {
        return minPercentage;
    }

    public int getMaxBacklogs() {
        return maxBacklogs;
    }
}