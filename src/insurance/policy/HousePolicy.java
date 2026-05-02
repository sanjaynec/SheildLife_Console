package insurance.policy;

public class HousePolicy extends InsurancePolicy {

    private double buildingValue;
    private double contentsValue;
    private boolean disasterCover;
    private boolean theftCover;

    public HousePolicy(int policyId,
                       double buildingValue,
                       double contentsValue,
                       boolean disasterCover,
                       boolean theftCover) {

        super(policyId, "House Insurance");
        this.buildingValue = buildingValue;
        this.contentsValue = contentsValue;
        this.disasterCover = disasterCover;
        this.theftCover = theftCover;

        this.description =
                "House insurance protects your home and household items " +
                "against fire, theft, and natural disasters.";

        calculatePremium();
    }

    @Override
    public void calculatePremium() {
        premium = buildingValue * 0.002;

        if (disasterCover)
            premium += 2000;

        if (theftCover)
            premium += 1500;
    }

    @Override
    public double estimateClaimAmount() {
        return (buildingValue * 0.7) + (contentsValue * 0.5);
    }
}
