
package service;

import java.util.ArrayList;
import java.util.List;

import model.User;
import model.Donor;
import model.NGO;
import model.Admin;

public class AuthenticationService {

    private List<Donor> donors = new ArrayList<>();
    private List<NGO> ngos = new ArrayList<>();

    private Admin admin;

    // Constructor: predefined admin account
    public AuthenticationService() {

        admin = new Admin(
            9001,
            "Administrator",
            "9999999999",
            "admin123"
        );
    }

    // Check whether user ID already exists
    private boolean isIdAvailable(int id) {

        if (admin.getUserId() == id) {
            return false;
        }

        for (Donor donor : donors) {
            if (donor.getUserId() == id) {
                return false;
            }
        }

        for (NGO ngo : ngos) {
            if (ngo.getUserId() == id) {
                return false;
            }
        }

        return true;
    }

    // Register donor
    public boolean registerDonor(Donor donor) {

        if (!isIdAvailable(donor.getUserId())) {
            System.out.println("User ID already exists!");
            return false;
        }

        donors.add(donor);

        System.out.println("Donor registered successfully!");
        return true;
    }

    // Register NGO
    public boolean registerNGO(NGO ngo) {

        if (!isIdAvailable(ngo.getUserId())) {
            System.out.println("User ID already exists!");
            return false;
        }

        ngos.add(ngo);

        System.out.println("NGO registered successfully!");
        return true;
    }

    // Login verification
    public User login(int userId, String password, String role) {

        if (role.equalsIgnoreCase("ADMIN")) {

            if (admin.getUserId() == userId &&
                admin.checkPassword(password)) {

                return admin;
            }
        }

        else if (role.equalsIgnoreCase("DONOR")) {

            for (Donor donor : donors) {

                if (donor.getUserId() == userId &&
                    donor.checkPassword(password)) {

                    return donor;
                }
            }
        }

        else if (role.equalsIgnoreCase("NGO")) {

            for (NGO ngo : ngos) {

                if (ngo.getUserId() == userId &&
                    ngo.checkPassword(password)) {

                    return ngo;
                }
            }
        }

        return null;
    }

    // Get registered donors
    public List<Donor> getDonors() {
        return donors;
    }

    // Get registered NGOs
    public List<NGO> getNGOs() {
        return ngos;
    }
}
