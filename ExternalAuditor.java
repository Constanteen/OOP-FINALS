public class ExternalAuditor extends UniversityRoles {
    private String organization;

    public ExternalAuditor(String id, String fullName, String organization) {
        super(id, fullName);
        this.organization = organization;
    }

    @Override
    public void registerToSystem() {
        System.out.println("[REG] External Auditor " + getfullName() + " from " + organization);
    }

    @Override
    public void enrollCourse(String courseCode, int units) {
        getCourses().add(courseCode + " [AUDIT]");
        System.out.println("[AUDIT] Added " + courseCode + " to audit list.");
    }

    @Override
    public double calculateTuitionOrStipend() {
        setBalance(getCourses().size() * 2000.0);
        return getBalance();
    }

    @Override
    public void applyScholarshipOrGrant(double percentage) {
        setBalance(getBalance() - (getBalance() * percentage));
        System.out.println("[BILLING] Corporate partner discount applied.");
    }

    @Override
    public void issueTranscriptOrRecord() {
        System.out.println("=== CERTIFICATE OF ATTENDANCE (NO CREDIT): " + getfullName() + " ===");
        System.out.println("Audited Courses: " + getCourses());
    }

    @Override
    public void approveClearance() {
        System.out.println("[CLEARANCE] Library/Campus pass " + (getBalance() <= 0 ? "ACTIVE" : "SUSPENDED"));
    }

    @Override
    public String showInfo() {
        return "[AUDITOR] " + getId() + " - " + getfullName() + " (" + organization + ")";
    }
}


