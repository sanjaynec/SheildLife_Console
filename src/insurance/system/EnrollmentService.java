package insurance.system;

import insurance.people.Agent;
import insurance.people.User;
import insurance.policy.InsurancePolicy;

public class EnrollmentService {

    /**
     * Enrolls a user for a selected insurance policy.
     * - Validates user
     * - Calculates premium
     * - Activates policy
     * - Calculates agent commission based on premium
     */
    public InsurancePolicy enroll(User user, Agent agent, InsurancePolicy policy) {

        if (user == null || !user.isRegistered()) {
            System.out.println("Enrollment failed: User not registered");
            return null;
        }

        if (policy == null) {
            System.out.println("Enrollment failed: Invalid policy");
            return null;
        }

        // Step 1: Calculate premium
        policy.calculatePremium();

        // Step 2: Activate policy (logical activation)
        System.out.println("Policy activated successfully");

        // Step 3: Agent commission based on PREMIUM (real-life logic)
        double commission = agent.calculateCommission(policy.getPremium());
        System.out.println("Agent commission earned: Rs." + commission);

        return policy;
    }
}
