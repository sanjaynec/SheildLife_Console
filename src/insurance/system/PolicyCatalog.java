package insurance.system;

import insurance.policy.InsurancePolicy;

public class PolicyCatalog {

    // Fixed policy slots (NO collections)
    private InsurancePolicy policy1;
    private InsurancePolicy policy2;
    private InsurancePolicy policy3;
    private InsurancePolicy policy4;
    private InsurancePolicy policy5;

    // Add policy to next available slot
    public boolean addPolicy(InsurancePolicy policy) {
        if (policy1 == null) {
            policy1 = policy;
            return true;
        } else if (policy2 == null) {
            policy2 = policy;
            return true;
        } else if (policy3 == null) {
            policy3 = policy;
            return true;
        } else if (policy4 == null) {
            policy4 = policy;
            return true;
        } else if (policy5 == null) {
            policy5 = policy;
            return true;
        }
        return false; // catalog full
    }

    // Remove policy by slot number
    public void removePolicy(int slot) {
        switch (slot) {
            case 1 -> policy1 = null;
            case 2 -> policy2 = null;
            case 3 -> policy3 = null;
            case 4 -> policy4 = null;
            case 5 -> policy5 = null;
            default -> System.out.println("Invalid slot number");
        }
    }

    // Get policy by slot
    public InsurancePolicy getPolicyBySlot(int slot) {
        return switch (slot) {
            case 1 -> policy1;
            case 2 -> policy2;
            case 3 -> policy3;
            case 4 -> policy4;
            case 5 -> policy5;
            default -> null;
        };
    }

    // Display available policies (summary only)
    public void displayAllPolicies() {
        System.out.println("\n--- AVAILABLE INSURANCE POLICIES ---");

        if (policy1 != null)
            System.out.println("1. " + policy1.getPolicyName());
        if (policy2 != null)
            System.out.println("2. " + policy2.getPolicyName());
        if (policy3 != null)
            System.out.println("3. " + policy3.getPolicyName());
        if (policy4 != null)
            System.out.println("4. " + policy4.getPolicyName());
        if (policy5 != null)
            System.out.println("5. " + policy5.getPolicyName());

        if (policy1 == null && policy2 == null && policy3 == null &&
            policy4 == null && policy5 == null) {
            System.out.println("No policies available");
        }
    }
}
