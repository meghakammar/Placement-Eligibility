import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Hardcoded Job Requirements (Infosys - Java Developer)
        String company = "Infosys";
        String role = "JavaDeveloper";
        double minPercentage = 65.0;
        int maxBacklogs = 0;
        int reqGradYear = 2026;

        // Read Candidate Details
        System.out.print("Enter Candidate Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Percentage: ");
        double percentage = scanner.nextDouble();

        System.out.print("Enter Backlogs: ");
        int backlogs = scanner.nextInt();

        System.out.print("Enter Graduation Year: ");
        int gradYear = scanner.nextInt();

        // Evaluate Rules
        boolean percentagePass = percentage >= minPercentage;
        boolean backlogsPass = backlogs <= maxBacklogs;
        boolean gradYearPass = gradYear == reqGradYear;

        boolean isEligible = percentagePass && backlogsPass && gradYearPass;

        // Display Output
        System.out.println("\n==========================================");
        System.out.println("PLACEMENT ELIGIBILITY RESULT");
        System.out.println("==========================================");
        System.out.println("Candidate : " + name);
        System.out.println("Company   : " + company);
        System.out.println("Role      : " + role);
        System.out.println();
        System.out.println("Percentage      : " + (percentagePass ? "PASS" : "FAIL"));
        System.out.println("Backlogs        : " + (backlogsPass ? "PASS" : "FAIL"));
        System.out.println("Graduation Year : " + (gradYearPass ? "PASS" : "FAIL"));
        System.out.println();
        System.out.println("Final Result : " + (isEligible ? "ELIGIBLE" : "NOT ELIGIBLE"));
        System.out.println("==========================================");

        scanner.close();
    }
}
