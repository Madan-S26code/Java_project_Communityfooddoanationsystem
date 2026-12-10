
package model;

public class Admin extends User {

    public Admin(int userId, String name,
                 String phone, String password) {

        super(userId, name, phone, password);
    }

    @Override
    public void displayRole() {
        System.out.println("Role: System Administrator");
    }
}
