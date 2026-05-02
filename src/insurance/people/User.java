package insurance.people;

public class User extends Person {

    private String address;
    private boolean registered;

    public User(int id, String name, String phone, String address) {
        super(id, name, phone);
        this.address = address;
        this.registered = true;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Policy Holder (User)");
    }

    public boolean isRegistered() {
        return registered;
    }

    public String getAddress() {
        return address;
    }
}
