import java.util.Scanner;

public class TeachingAssistant extends UniversityRoles {
    private String assignedCourse;
    private double monthlyStipend = 18000.0;

    public TeachingAssistant(String id, String fullName, String assignedCourse) {
        super(id, fullName);
        this.assignedCourse = assignedCourse;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Teaching Assistant " + getfullName() + " assigned to assist " + assignedCourse);
    }

    @Override
    public double calculateTuitionOrStipend() {
        double grossTuition = (getTotalUnits() * 2800.0) + 6000.0;
        setBalance(grossTuition - monthlyStipend);
        return getBalance();
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        monthlyStipend += (monthlyStipend * percentage);
        System.out.println("[PAYROLL] Increased TA stipend to PHP " + monthlyStipend);
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== TA RECORD: " + getfullName() + " (Assisting: " + assignedCourse + ") ===");
        System.out.println("Enrolled: " + getCourses() + " | Net Ledger: PHP " + getBalance());
    }

    @Override
    public String showInfo() {
        return "[TA] " + getId() + " - " + getfullName() + " (Assisting: " + assignedCourse + ")";
    }

    @Override
    public void performSpecialUpdate(Scanner scanner) {
        System.out.print("New Monthly Stipend: ");
        double newStipend = Double.parseDouble(scanner.nextLine().trim());
        if (newStipend >= 0) {
            this.monthlyStipend = newStipend;
            System.out.println("Updated successfully.");
        } else {
            System.out.println("[ERROR] Stipend cannot be negative.");
        }
    }
}


