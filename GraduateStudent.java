import java.util.Scanner;

public class GraduateStudent extends UniversityRoles {
    private String thesisTopic;
    private double researchGrant = 0.0;

    public GraduateStudent(String id, String fullName, String thesisTopic) {
        super(id, fullName);
        this.thesisTopic = thesisTopic;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Grad Student " + getfullName() + " (" + getId() + ") | Thesis: " + thesisTopic);
    }

    @Override
    protected boolean canEnroll(int units) {
        if (getTotalUnits() + units > 12) {
            System.out.println("[ERROR] Grad max unit load (12) exceeded for " + getfullName());
            return false;
        }
        return true;
    }

    @Override
    public double calculateTuitionOrStipend() {
        double ratePerUnit = 2800.0;
        double labAndLibraryFee = 6000.0;
        double gross = (getTotalUnits() * ratePerUnit) + labAndLibraryFee;
        setBalance(gross - researchGrant);
        if (getBalance() < 0) setBalance(0);
        return getBalance();
    }

    @Override
    public void applyScholarshipOrGrant(double flatAmount) {
        this.researchGrant = flatAmount;
        System.out.println("[GRANT] Applied research grant of PHP " + flatAmount + " to " + getfullName());
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== GRADUATE RECORD: " + getfullName() + " [" + getId() + "] ===");
        System.out.println("Thesis: " + thesisTopic + " | Units: " + getTotalUnits());
        System.out.println("Courses: " + getCourses());
        System.out.println("Current Balance: PHP " + getBalance());
    }

    @Override
    public String showInfo() {
        return "[GRAD] " + getId() + " - " + getfullName() + " (Thesis: " + thesisTopic + ")";
    }

    @Override
    public void performSpecialUpdate(Scanner scanner) {
        System.out.print("New Thesis Topic: ");
        String topic = scanner.nextLine().trim();
        if (!topic.isEmpty()) {
            this.thesisTopic = topic;
            System.out.println("Updated successfully.");
        } else {
            System.out.println("[ERROR] Thesis topic cannot be empty.");
        }
    }
}


