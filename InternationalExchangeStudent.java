import java.util.Scanner;

public class InternationalExchangeStudent extends UniversityRoles {
    private String homeUniversity;
    private String visaStatus;
    
    public InternationalExchangeStudent(String id, String fullName, String homeUniversity, String visaStatus) {
        super(id, fullName);
        this.homeUniversity = homeUniversity;
        this.visaStatus = visaStatus;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Exchange Student " + getfullName() + " from " + homeUniversity + " (Visa: " + visaStatus + ")");
    }

    @Override
    protected boolean canEnroll(int units) {
        if (!visaStatus.equalsIgnoreCase("ACTIVE")) {
            System.out.println("[ERROR] Cannot enroll. Visa is not ACTIVE.");
            return false;
        }
        return true;
    }

    @Override
    public double calculateTuitionOrStipend() {
        double adminFee = 5000.0;
        double foreignStudentSurcharge = 7500.0;
        setBalance(adminFee + foreignStudentSurcharge);
        return getBalance();
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        setBalance(getBalance() - (7500.0 * percentage));
        System.out.println("[GRANT] Applied partner MOU discount to surcharge.");
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== EXCHANGE RECORD: " + getfullName() + " (" + homeUniversity + ") ===");
        System.out.println("Visa: " + visaStatus + " | Courses: " + getCourses() + " | Due: PHP " + getBalance());
    }

    @Override
    public void approveClearance() {
        if (getBalance() <= 0 && visaStatus.equalsIgnoreCase("ACTIVE")) {
            setCleared(true);
            System.out.println("[CLEARANCE] Exchange student cleared for departure/exams.");
        } else {
            setCleared(false);
            System.out.println("[CLEARANCE] HOLD: Check balance or visa status.");
        }
    }
    
    @Override
    public String showInfo() {
        return "[EXCHANGE] " + getId() + " - " + getfullName() + " (" + homeUniversity + ")";
    }

    @Override
    public void performSpecialUpdate(Scanner scanner) {
        System.out.print("New Visa Status (ACTIVE/EXPIRED): ");
        String status = scanner.nextLine().trim();
        if (status.equalsIgnoreCase("ACTIVE") || status.equalsIgnoreCase("EXPIRED")) {
            this.visaStatus = status.toUpperCase();
            System.out.println("Updated successfully.");
        } else {
            System.out.println("[ERROR] Invalid visa status.");
        }
    }
}


