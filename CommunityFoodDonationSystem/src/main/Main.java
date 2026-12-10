
package main;

import java.util.Scanner;

import model.User;
import model.Donor;
import model.NGO;
import model.Admin;
import model.FoodDonation;
import model.DonationStatus;

import service.AuthenticationService;
import service.DonationService;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static AuthenticationService auth =
            new AuthenticationService();

    static DonationService service =
            new DonationService();

    static int donationCounter = 1;

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n==================================");
            System.out.println(" COMMUNITY FOOD DONATION SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Donor Portal");
            System.out.println("2. NGO Portal");
            System.out.println("3. Admin Portal");
            System.out.println("4. Register as Donor");
            System.out.println("5. Register as NGO");
            System.out.println("6. Exit");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    login("DONOR");
                    break;

                case 2:
                    login("NGO");
                    break;

                case 3:
                    login("ADMIN");
                    break;

                case 4:
                    registerDonor();
                    break;

                case 5:
                    registerNGO();
                    break;

                case 6:
                    System.out.println(
                        "Thank you for using our system!"
                    );
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);

        sc.close();
    }

    // Safe integer input
    static int readInt(String message) {

        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    // Donor registration
    static void registerDonor() {

        System.out.println("\n===== DONOR REGISTRATION =====");

        int id = readInt("Enter User ID: ");

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Create Password: ");
        String password = sc.nextLine();

        System.out.print("Enter Organization Name: ");
        String organization = sc.nextLine();

        Donor donor = new Donor(
            id, name, phone, password, organization
        );

        auth.registerDonor(donor);
    }

    // NGO registration
    static void registerNGO() {

        System.out.println("\n===== NGO REGISTRATION =====");

        int id = readInt("Enter User ID: ");

        System.out.print("Enter Contact Person Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone: ");
        String phone = sc.nextLine();

        System.out.print("Create Password: ");
        String password = sc.nextLine();

        System.out.print("Enter NGO Name: ");
        String ngoName = sc.nextLine();

        NGO ngo = new NGO(
            id, name, phone, password, ngoName
        );

        auth.registerNGO(ngo);
    }

    // Login system
    static void login(String role) {

        System.out.println("\n===== " + role + " LOGIN =====");

        int id = readInt("Enter User ID: ");

        System.out.print("Enter Password: ");
        String password = sc.nextLine();

        User user = auth.login(id, password, role);

        if (user == null) {
            System.out.println("Invalid ID or Password!");
            return;
        }

        System.out.println("\nLogin successful!");
        System.out.println("Welcome, " + user.getName());

        user.displayRole();

        if (role.equals("DONOR")) {
            donorDashboard((Donor) user);
        }

        else if (role.equals("NGO")) {
            ngoDashboard((NGO) user);
        }

        else if (role.equals("ADMIN")) {
            adminDashboard((Admin) user);
        }
    }

    // Donor dashboard
    static void donorDashboard(Donor donor) {

        int choice;

        do {
            System.out.println("\n===== DONOR DASHBOARD =====");

            System.out.println("1. Add Food Donation");
            System.out.println("2. View My Donations");
            System.out.println("3. Logout");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:

                    System.out.print("Enter Food Name: ");
                    String foodName = sc.nextLine();

                    int quantity = readInt("Enter Quantity: ");

                    if (foodName.trim().isEmpty() || quantity <= 0) {
                        System.out.println("Invalid food details.");
                        break;
                    }

                    FoodDonation donation = new FoodDonation(
                        donationCounter++,
                        foodName,
                        quantity,
                        donor
                    );

                    service.addDonation(donation);
                    break;

                case 2:
                    service.viewDonorDonations(
                        donor.getUserId()
                    );
                    break;

                case 3:
                    System.out.println("Donor logged out.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);
    }

    // NGO dashboard
    static void ngoDashboard(NGO ngo) {

        int choice;

        do {
            System.out.println("\n===== NGO DASHBOARD =====");

            System.out.println("1. View Available Donations");
            System.out.println("2. Accept Donation");
            System.out.println("3. View My Accepted Donations");
            System.out.println("4. Update Collection Status");
            System.out.println("5. Update Distribution Status");
            System.out.println("6. Logout");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    service.displayAvailableDonations();
                    break;

                case 2:

                    service.displayAvailableDonations();

                    int donationId =
                        readInt("Enter Donation ID to accept: ");

                    service.acceptDonation(donationId, ngo);
                    break;

                case 3:
                    service.viewNGODonations(ngo.getUserId());
                    break;

                case 4:

                    int collectId =
                        readInt("Enter Donation ID: ");

                    service.updateDonationStatus(
                        collectId, ngo, DonationStatus.COLLECTED
                    );
                    break;

                case 5:

                    int distributeId =
                        readInt("Enter Donation ID: ");

                    service.updateDonationStatus(
                        distributeId, ngo,
                        DonationStatus.DISTRIBUTED
                    );
                    break;

                case 6:
                    System.out.println("NGO logged out.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // Admin dashboard
    static void adminDashboard(Admin admin) {

        int choice;

        do {
            System.out.println("\n===== ADMIN DASHBOARD =====");

            System.out.println("1. View All Donors");
            System.out.println("2. View All NGOs");
            System.out.println("3. View All Donations");
            System.out.println("4. View Donation Statistics");
            System.out.println("5. Logout");

            choice = readInt("Enter choice: ");

            switch (choice) {

                case 1:
                    service.viewDonors(auth.getDonors());
                    break;

                case 2:
                    service.viewNGOs(auth.getNGOs());
                    break;

                case 3:
                    service.viewAllDonations();
                    break;

                case 4:
                    service.displayStatistics();
                    break;

                case 5:
                    System.out.println("Admin logged out.");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}
