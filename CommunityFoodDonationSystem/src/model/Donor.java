
package model;

public class Donor extends User {

    private String organizationName;

    public Donor(int userId, String name, String phone,
                 String password, String organizationName) {

        super(userId, name, phone, password);
        this.organizationName = organizationName;
    }

    public String getOrganizationName() {
        return organizationName;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Food Donor");
        System.out.println("Organization: " + organizationName);
    }
}
