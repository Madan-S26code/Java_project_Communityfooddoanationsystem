
package model;

public class NGO extends User {

    private String ngoName;

    public NGO(int userId, String name, String phone,
               String password, String ngoName) {

        super(userId, name, phone, password);
        this.ngoName = ngoName;
    }

    public String getNgoName() {
        return ngoName;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: NGO");
        System.out.println("NGO Name: " + ngoName);
    }
}
