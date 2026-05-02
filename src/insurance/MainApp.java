package insurance;

import java.util.Scanner;

import insurance.people.Admin;
import insurance.people.Agent;
import insurance.people.User;

import insurance.policy.*;
import insurance.system.PolicyCatalog;
import insurance.system.EnrollmentService;

public class MainApp {

    private static PolicyCatalog catalog = new PolicyCatalog();
    private static EnrollmentService enrollmentService = new EnrollmentService();

    private static User registeredUser = null;
    private static InsurancePolicy activePolicy = null;

    // enrollment request state
    private static InsurancePolicy requestedPolicy = null;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Admin admin = new Admin(1, "Admin", "0000000000");
        Agent agent = new Agent(101, "Agent Ravi", "9999999999", 5001);

        // default policies (product catalog)
        catalog.addPolicy(new LifePolicy(1001, 30, 500000, 20));
        catalog.addPolicy(new VehiclePolicy(1002, "Car", 400000, 2));
        catalog.addPolicy(new HousePolicy(1003, 3000000, 800000, true, true));

        while (true) {
            System.out.println("\n===== INSURANCE MANAGEMENT SYSTEM =====");
            System.out.println("1. Admin");
            System.out.println("2. Agent");
            System.out.println("3. User");
            System.out.println("4. Exit");
            System.out.print("Select Role: ");

            int role = sc.nextInt();
            sc.nextLine();

            switch (role) {
                case 1 -> adminMenu(sc, admin);
                case 2 -> agentMenu(sc, agent);
                case 3 -> userMenu(sc);
                case 4 -> {
                    System.out.println("System closed.");
                    sc.close();
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    // ================= ADMIN MENU =================
    private static void adminMenu(Scanner sc, Admin admin) {

        System.out.println("\n--- ADMIN MENU ---");
        System.out.println("1. Add Policy");
        System.out.println("2. View Policies");
        System.out.println("3. Remove Policy");
        System.out.println("4. Back");
        System.out.print("Choice: ");

        int ch = sc.nextInt();

        switch (ch) {
            case 1 -> {
                System.out.println("1. Life  2. Vehicle  3. House");
                System.out.print("Select type: ");
                int t = sc.nextInt();

                InsurancePolicy p = null;
                if (t == 1)
                    p = new LifePolicy(2001, 40, 700000, 15);
                else if (t == 2)
                    p = new VehiclePolicy(2002, "Bike", 120000, 1);
                else if (t == 3)
                    p = new HousePolicy(2003, 2500000, 600000, false, true);

                if (p != null && catalog.addPolicy(p))
                    System.out.println("Policy added");
                else
                    System.out.println("Catalog full");
            }
            case 2 -> catalog.displayAllPolicies();
            case 3 -> {
                System.out.print("Enter slot to remove: ");
                int s = sc.nextInt();
                catalog.removePolicy(s);
                System.out.println("Removed (if existed)");
            }
            case 4 -> { }
            default -> System.out.println("Invalid");
        }
    }

    // ================= USER MENU =================
    private static void userMenu(Scanner sc) {

        System.out.println("\n--- USER MENU ---");
        System.out.println("1. Register");
        System.out.println("2. View Policies");
        System.out.println("3. View Policy Details");
        System.out.println("4. Enroll Policy");
        System.out.println("5. View My Policy");
        System.out.println("6. Back");
        System.out.print("Choice: ");

        int ch = sc.nextInt();
        sc.nextLine();

        switch (ch) {
            case 1 -> {
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Phone: ");
                String phone = sc.nextLine();
                System.out.print("Address: ");
                String address = sc.nextLine();

                registeredUser = new User(1, name, phone, address);
                System.out.println("User registered");
            }

            case 2 -> catalog.displayAllPolicies();

            case 3 -> {
                System.out.print("Enter policy slot: ");
                int slot = sc.nextInt();
                InsurancePolicy p = catalog.getPolicyBySlot(slot);
                if (p != null)
                    p.displayFullDetails();
                else
                    System.out.println("Invalid slot");
            }

            case 4 -> {
                if (registeredUser == null) {
                    System.out.println("Please register first");
                    return;
                }
                catalog.displayAllPolicies();
                System.out.print("Select policy slot to enroll: ");
                int slot = sc.nextInt();
                InsurancePolicy p = catalog.getPolicyBySlot(slot);

                if (p != null) {
                    requestedPolicy = p;
                    System.out.println("Enrollment request sent to Agent Ravi");
                } else {
                    System.out.println("Invalid policy");
                }
            }

            case 5 -> {
                if (activePolicy != null)
                    activePolicy.displayFullDetails();
                else
                    System.out.println("No active policy");
            }

            case 6 -> { }
            default -> System.out.println("Invalid choice");
        }
    }

    // ================= AGENT MENU =================
    // ================= AGENT MENU =================
private static void agentMenu(Scanner sc, Agent agent) {

    System.out.println("\n--- AGENT MENU ---");
    System.out.println("1. Process Enrollment");
    System.out.println("2. View Commission");
    System.out.println("3. Back");
    System.out.print("Choice: ");

    int ch = sc.nextInt();
    sc.nextLine();

    switch (ch) {

        case 1 -> {

            if (requestedPolicy == null || registeredUser == null) {
                System.out.println("No enrollment request available");
                return;
            }

            InsurancePolicy userPolicy = null;

            // -------- LIFE INSURANCE --------
            if (requestedPolicy instanceof LifePolicy) {

                System.out.println("Collecting LIFE INSURANCE details");
                System.out.print("Enter Age: ");
                int age = sc.nextInt();

                System.out.print("Enter Sum Assured: ");
                double sum = sc.nextDouble();

                System.out.print("Enter Policy Term (years): ");
                int term = sc.nextInt();

                userPolicy = new LifePolicy(3001, age, sum, term);
            }

            // -------- VEHICLE INSURANCE --------
            else if (requestedPolicy instanceof VehiclePolicy) {

                sc.nextLine();
                System.out.println("Collecting VEHICLE INSURANCE details");

                System.out.print("Enter Vehicle Type (Car/Bike): ");
                String type = sc.nextLine();

                System.out.print("Enter IDV Value: ");
                double idv = sc.nextDouble();

                System.out.print("Enter Vehicle Age (years): ");
                int vAge = sc.nextInt();

                userPolicy = new VehiclePolicy(3002, type, idv, vAge);
            }

            // -------- HOUSE INSURANCE --------
            else if (requestedPolicy instanceof HousePolicy) {

                System.out.println("Collecting HOUSE INSURANCE details");

                System.out.print("Enter Building Value: ");
                double building = sc.nextDouble();

                System.out.print("Enter Contents Value: ");
                double contents = sc.nextDouble();

                System.out.print("Disaster Cover (true/false): ");
                boolean disaster = sc.nextBoolean();

                System.out.print("Theft Cover (true/false): ");
                boolean theft = sc.nextBoolean();

                userPolicy = new HousePolicy(
                        3003, building, contents, disaster, theft);
            }

            if (userPolicy != null) {
                activePolicy = enrollmentService.enroll(
                        registeredUser, agent, userPolicy);

                requestedPolicy = null;
                System.out.println("Enrollment completed successfully");
            } else {
                System.out.println("Enrollment failed");
            }
        }

        case 2 -> System.out.println(
                "Total Commission: Rs." + agent.getTotalCommission());

        case 3 -> { }

        default -> System.out.println("Invalid choice");
    }
}
}