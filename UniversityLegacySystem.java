import java.util.ArrayList;
import java.util.Scanner;
import java.util.LinkedHashMap;
import java.util.Map;

abstract class UniversityRoles implements Registration, Enrollment, Finance, Records {
	private String id;
	private String fullName;
	private ArrayList<String> courses = new ArrayList<>();
	private int totalUnits = 0;
	private double balance = 0.0;
	private boolean cleared = false;

	public UniversityRoles(String id, String fullName) {
		this.id = id;
		this.fullName = fullName;
	}

	public String getId() {
		return id;
	}

	public String getfullName() {
		return fullName;
	}
	public ArrayList<String> getCourses() {
		return courses;
	}

	public int getTotalUnits() {
		return totalUnits;
	}

	protected void setTotalUnits(int totalUnits) {
		this.totalUnits = totalUnits;
	}

	public double getBalance() {
		return balance;
	}

	protected void setBalance(double balance) {
		this.balance = balance;
	}
	public boolean isCleared() {
		return cleared;
	}

	protected void setCleared(boolean cleared) {
		this.cleared = cleared;
	}

	@Override
	public void enrollCourse(String courseCode, int units) {
		if (!canEnroll(units)) {
			return;
		}
		courses.add(courseCode + " (" + units + "u)");
		totalUnits += units;
		System.out.println("[ENROLL] Added " + courseCode + " to " + fullName);
	}

	protected boolean canEnroll(int units) {
		return true;
	}

	@Override
	public void dropCourse(String courseCode) {
		for (int i = 0; i != courses.size(); i++) {
			String entry = courses.get(i);
			if (entry.startsWith(courseCode)) {
				courses.remove(i);
				int start = entry.indexOf('(');
				int end = entry.indexOf("u)");
				if (start != -1 && end != -1) {
					int droppedUnits = Integer.parseInt(entry.substring(start + 1, end));
					totalUnits = Math.max(0, totalUnits - droppedUnits);
				}
				System.out.println("[DROP] Dropped " + courseCode + " for " + fullName);
				return;
			}
		}
		System.out.println("[WARN] Course not found.");
	}

	@Override
	public void processPayment(double amount) {
		if (amount <= 0) {
			System.out.println("[ERROR] Invalid payment amount.");
			return;
		}
		balance -= amount;
		System.out.println("[BILLING] Payment of PHP " + amount + " received. Remaining balance: PHP " + balance);
	}

	@Override
	public void approveClearance() {
		if (balance <= 0) {
			cleared = true;
			System.out.println("[CLEARANCE] " + fullName + " is CLEARED.");
		} else {
			cleared = false;
			System.out.println("[CLEARANCE] HOLD: " + fullName + " still owes PHP " + balance);
		}
	}

	public void performSpecialUpdate(Scanner scanner) {
		System.out.println("[INFO] No special administrative attributes available for " + getfullName() + ".");
	}


	public abstract String showInfo();
}


public class UniversityLegacySystem {

	private record Option(String title, Runnable action) {}

	private final ArrayList<UniversityRoles> database = new ArrayList<>();
	private final Map<String, Option> menu = new LinkedHashMap<>();
	private final Scanner in;

	public UniversityLegacySystem(Scanner in) {
		this.in = in;

		menu.put("1", new Option("List All Registered Records", this::listAll));
		menu.put("2", new Option("Register New Person", this::register));
		menu.put("3", new Option("Enroll Course", this::enroll));
		menu.put("4", new Option("Assess Tuition / Billing & Apply Grant", this::assess));
		menu.put("5", new Option("Process Payment", this::pay));
		menu.put("6", new Option("View Official Record & Check Clearance", this::viewRecord));
		menu.put("7", new Option("Special Administrative Update", this::special));

		members();
	}

	private void members() {
		database.add(new RegularUndergrad("2026-001", "Maria Santos", "BS Information Technology"));
		database.add(new GraduateStudent("2026-002", "Juan Dela Cruz", "AI in Distributed Systems"));
		database.add(new InternationalExchangeStudent("2026-003", "Kenji Takahashi", "Tokyo Tech", "ACTIVE"));
		database.add(new TeachingAssistant("2026-004", "Elena Reyes", "CS101 - Intro to Programming"));
		database.add(new ExternalAuditor("2026-005", "Carlos Mendoza", "Department of Science and Tech"));
	}

	void run() {
		while (true) {
			System.out.println("\n=======================================================");
			System.out.println("   UNIVERSITY ENROLLMENT & BILLING SYSTEM (REFACTORED) ");
			System.out.println("=======================================================");
			menu.forEach((k, o) -> System.out.println(k + ". " + o.title()));
			System.out.println("0. Exit System");
			System.out.print("Select option: ");

			String choice = in.nextLine();
			if (choice.equals("0")) {
				System.out.println("Shutting down University Legacy System...");
				return;
			}

			Option opt = menu.get(choice);
			if (opt == null) {
				System.out.println("Invalid option.");
				continue;
			}

			try {
				opt.action().run();
			} catch (NumberFormatException e) {
				System.out.println("[ERROR] Invalid number entered.");
			}
		}
	}

	private void listAll() {
		for (int i = 0; i != database.size(); i++) {
			System.out.println(i + ": " + database.get(i).showInfo());
		}
	}

	private void register() {
		System.out.print("Type (1=Undergrad, 2=Grad, 3=Exchange, 4=TA, 5=Auditor): ");
		String type = in.nextLine();
		if (!type.matches("[1-5]")) {
			System.out.println("[ERROR] Unknown type.");
			return;
		}

		System.out.print("Enter ID: ");
		String id = in.nextLine();
		System.out.print("Enter Full Name: ");
		String name = in.nextLine();

		UniversityRoles m = switch (type) {
		case "1" -> {
				    System.out.print("Enter Degree Program: ");
				    yield new RegularUndergrad(id, name, in.nextLine());
				}
			case "2" -> {
					    System.out.print("Enter Thesis Topic: ");
					    yield new GraduateStudent(id, name, in.nextLine());
					}
				case "3" -> {
						    System.out.print("Enter Home University: ");
						    String uni = in.nextLine();
						    System.out.print("Enter Visa Status (ACTIVE/EXPIRED): ");
						    yield new InternationalExchangeStudent(id, name, uni, in.nextLine());
						}
					case "4" -> {
							    System.out.print("Enter Assigned Course to Assist: ");
							    yield new TeachingAssistant(id, name, in.nextLine());
							}
							default -> {
							System.out.print("Enter External Organization: ");
							yield new ExternalAuditor(id, name, in.nextLine());
						}
		};

		m.registerToSystem();
		database.add(m);
	}

	private void enroll() {
		UniversityRoles m = select();
		if (m == null) return;

		System.out.print("Course Code (e.g., IT202): ");
		String code = in.nextLine();
		System.out.print("Units: ");
		int units = Integer.parseInt(in.nextLine());
		m.enrollCourse(code, units);
	}

	private void assess() {
		UniversityRoles m = select();
		if (m == null) return;

		double initialDue = m.calculateTuitionOrStipend();
		System.out.println("[ASSESSMENT] Initial Computed Amount: PHP " + initialDue);
		System.out.print("Apply Grant/Discount? (y/n): ");
		if (in.nextLine().equalsIgnoreCase("y")) {
			if (m instanceof GraduateStudent) {
				System.out.print("Enter flat research grant in PHP: ");
			} else {
				System.out.print("Enter discount rate (e.g., 0.20 for 20%): ");
			}
			double val = Double.parseDouble(in.nextLine());
			m.applyScholarshipOrGrant(val);
			System.out.println("[ASSESSMENT] Updated Amount: PHP " + m.calculateTuitionOrStipend());
		}
	}

	private void pay() {
		UniversityRoles m = select();
		if (m == null) return;

		System.out.print("Enter Payment Amount (PHP): ");
		double amt = Double.parseDouble(in.nextLine());
		m.processPayment(amt);
	}

	private void viewRecord() {
		UniversityRoles m = select();
		if (m == null) return;

		m.issueTranscriptOrRecord();
		m.approveClearance();
	}

	private void special() {
		UniversityRoles m = select();
		if (m == null) return;

		m.performSpecialUpdate(in);
	}

	private UniversityRoles select() {
		System.out.print("Enter Record Index (0 to " + (database.size() - 1) + "): ");
		int idx = Integer.parseInt(in.nextLine());
		if (0 > idx || idx >= database.size()) {
			System.out.println("[ERROR] Invalid index.");
			return null;
		}
		return database.get(idx);
	}

	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			new UniversityLegacySystem(sc).run();
		}
	}
}

