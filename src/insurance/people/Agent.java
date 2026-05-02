package insurance.people;

public class Agent extends Person {

    private int agentCode;
    private double totalCommission;

    public Agent(int id, String name, String phone, int agentCode) {
        super(id, name, phone);
        this.agentCode = agentCode;
        this.totalCommission = 0.0;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Insurance Agent");
    }

    public double calculateCommission(double premium) {
        double commission = premium * 0.05; // 5% commission
        totalCommission += commission;
        return commission;
    }

    public double getTotalCommission() {
        return totalCommission;
    }
}
