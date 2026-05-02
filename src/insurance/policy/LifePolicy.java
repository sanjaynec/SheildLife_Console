package insurance.policy;

public class LifePolicy extends InsurancePolicy {

    private int age;
    private double sumAssured;
    private int policyTerm;

    public LifePolicy(int policyId, int age, double sumAssured, int policyTerm) {
        super(policyId, "Life Insurance");
        this.age = age;
        this.sumAssured = sumAssured;
        this.policyTerm = policyTerm;

        this.description =
                "Life insurance provides financial protection to your family " +
                "and offers a maturity benefit after the policy term.";

        calculatePremium();
    }

    @Override
    public void calculatePremium() {
        premium = (sumAssured / 1000) * age;
    }

    @Override
    public double estimateClaimAmount() {
        double bonus = sumAssured * 0.05 * policyTerm;
        return sumAssured + bonus;
    }
}
