package insurance.policy;

public class VehiclePolicy extends InsurancePolicy {

    private String vehicleType;
    private double idvValue;
    private int vehicleAge;

    public VehiclePolicy(int policyId, String vehicleType,
                         double idvValue, int vehicleAge) {
        super(policyId, "Vehicle Insurance");
        this.vehicleType = vehicleType;
        this.idvValue = idvValue;
        this.vehicleAge = vehicleAge;

        this.description =
                "Vehicle insurance covers financial loss due to accidents, " +
                "theft, or damage to your vehicle.";

        calculatePremium();
    }

    @Override
    public void calculatePremium() {
        premium = idvValue * 0.02;
    }

    @Override
    public double estimateClaimAmount() {
        double depreciation;

        if (vehicleAge < 1)
            depreciation = 0.05;
        else if (vehicleAge <= 3)
            depreciation = 0.15;
        else
            depreciation = 0.30;

        return idvValue - (idvValue * depreciation);
    }
}
