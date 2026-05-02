package insurance.policy;

public abstract class InsurancePolicy {

    protected int policyId;
    protected String policyName;
    protected double premium;
    protected String description;
    protected String termsAndConditions;

    public InsurancePolicy(int policyId, String policyName) {
        this.policyId = policyId;
        this.policyName = policyName;
        this.termsAndConditions =
                "Premium must be paid yearly. Claims are subject to approval.";
    }

    // ABSTRACT METHODS (POLYMORPHISM)
    public abstract void calculatePremium();
    public abstract double estimateClaimAmount();

    // COMMON METHODS
    public void displaySummary() {
        System.out.println("Policy ID   : " + policyId);
        System.out.println("Policy Name : " + policyName);
        System.out.println("Premium     : Rs." + premium);
    }

    public void displayFullDetails() {
        displaySummary();
        System.out.println("Description : " + description);
        System.out.println("Terms       : " + termsAndConditions);
        System.out.println("Estimated Benefit : Rs." + estimateClaimAmount());
    }

    public String getPolicyName() {
        return policyName;
    }
    public double getPremium() {
    return premium;
}
}
