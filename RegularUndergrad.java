public class RegularUndergrad extends UniversityRoles {
    private String program;
    private double discountRate = 0.0;

    public RegularUndergrad(String id, String fullName, String program) {
        super(id, fullName);
        this.program = program;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] Undergrad " + getfullName() + " (" + getId() + ") registered under " + program);
    }


    @Override
    protected boolean canEnroll(int units) {
        if (getTotalUnits() + units > 24) {
            System.out.println("[ERROR] Max unit load (24) exceeded for " + getfullName());
            return false;
        }
        return true;
    }


    @Override
    public double calculateTuitionOrStipend() {
        double ratePerUnit = 1500.0;
        double miscFee = 4500.0;
        double gross = (getTotalUnits() * ratePerUnit) + miscFee;
        setBalance(gross - (gross * discountRate));
        return getBalance();
    }


    @Override
    public void applyScholarshipOrGrant(double percentage) {
        this.discountRate = percentage;
        System.out.println("[GRANT] Applied " + (percentage * 100) + "% discount to " + getfullName());
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== OFFICIAL RECORD: " + getfullName() + " [" + getId() + "] ===");
        System.out.println("Program: " + program + " | Units: " + getTotalUnits());
        System.out.println("Courses: " + getCourses());
        System.out.println("Current Balance: PHP " + getBalance());
    }


    @Override
    public String showInfo() {
        return "[UNDERGRAD] " + getId() + " - " + getfullName() + " (" + program + ")";
    }
}


