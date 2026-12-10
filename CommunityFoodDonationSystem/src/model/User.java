
package model;

public abstract class User {

    private int userId;
    private String name;
    private String phone;
    private String password;

    public User(int userId, String name,
                String phone, String password) {

        this.userId = userId;
        this.name = name;
        this.phone = phone;
        this.password = password;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public abstract void displayRole();
}
