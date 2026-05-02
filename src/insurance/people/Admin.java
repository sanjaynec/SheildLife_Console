package insurance.people;

public class Admin extends Person {

    public Admin(int id, String name, String phone) {
        super(id, name, phone);
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Admin");
    }
}
