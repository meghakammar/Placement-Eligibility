
import java.util.HashSet;
import java.util.Set;

public class Candidate {

    private final String name;
    private final double percentage;
    private final int backlogs;
    private final int graduationYear;
    private final Set<String> skills;

    public Candidate(String name, double percentage, int backlogs, int graduationYear, Set<String> skills) {
        this.name = name;
        this.percentage = percentage;
        this.backlogs = backlogs;
        this.graduationYear = graduationYear;
        this.skills = new HashSet<>();
        if (skills != null) {
            for (String skill : skills) {
                if (skill != null && !skill.trim().isEmpty()) {
                    this.skills.add(skill.trim().toLowerCase());
                }
            }
        }
    }

    public String getName() {
        return name;
    }

    public double getPercentage() {
        return percentage;
    }

    public int getBacklogs() {
        return backlogs;
    }

    public int getGraduationYear() {
        return graduationYear;
    }

    public Set<String> getSkills() {
        return new HashSet<>(skills);
    }

    public boolean hasSkill(String skill) {
        if (skill == null) {
            return false;
        }
        return skills.contains(skill.trim().toLowerCase());
    }
}
