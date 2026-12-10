
package service;

import java.util.ArrayList;
import java.util.List;

import interfaces.DonationOperations;
import model.Donor;
import model.NGO;
import model.FoodDonation;
import model.DonationStatus;

public class DonationService implements DonationOperations {

    private List<FoodDonation> donations = new ArrayList<>();

    // Add a new donation
    @Override
    public void addDonation(FoodDonation donation) {
        donations.add(donation);
        System.out.println("Food donation added successfully!");
    }

    // Display available donations
    @Override
    public void displayAvailableDonations() {

        System.out.println("\n===== AVAILABLE DONATIONS =====");

        boolean found = false;

        for (FoodDonation d : donations) {

            if (d.getStatus() == DonationStatus.AVAILABLE) {
                displayDonation(d);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available donations.");
        }
    }

    // Accept a donation
    @Override
    public boolean acceptDonation(int donationId, NGO ngo) {

        for (FoodDonation d : donations) {

            if (d.getDonationId() == donationId &&
                d.getStatus() == DonationStatus.AVAILABLE) {

                d.acceptDonation(ngo);

                System.out.println("Donation accepted successfully!");
                return true;
            }
        }

        System.out.println("Donation unavailable or not found.");
        return false;
    }

    // Display a single donation
    private void displayDonation(FoodDonation d) {

        System.out.println("\nDonation ID: " + d.getDonationId());
        System.out.println("Food: " + d.getFoodName());
        System.out.println("Quantity: " + d.getQuantity());
        System.out.println("Donor: " + d.getDonor().getName());
        System.out.println("Status: " + d.getStatus());

        if (d.getAcceptedBy() != null) {
            System.out.println("Accepted by: "
                    + d.getAcceptedBy().getNgoName());
        }

        System.out.println("----------------------------");
    }

    // Donor views their own donations
    public void viewDonorDonations(int donorId) {

        System.out.println("\n===== MY DONATIONS =====");

        boolean found = false;

        for (FoodDonation d : donations) {

            if (d.getDonor().getUserId() == donorId) {
                displayDonation(d);
                found = true;
            }
        }

        if (!found) {
            System.out.println("You have not added any donations.");
        }
    }

    // NGO views accepted donations
    public void viewNGODonations(int ngoId) {

        System.out.println("\n===== MY ACCEPTED DONATIONS =====");

        boolean found = false;

        for (FoodDonation d : donations) {

            if (d.getAcceptedBy() != null &&
                d.getAcceptedBy().getUserId() == ngoId) {

                displayDonation(d);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No accepted donations found.");
        }
    }

    // NGO updates collection/distribution status
    public boolean updateDonationStatus(
            int donationId, NGO ngo, DonationStatus newStatus) {

        for (FoodDonation d : donations) {

            if (d.getDonationId() == donationId &&
                d.getAcceptedBy() != null &&
                d.getAcceptedBy().getUserId() == ngo.getUserId()) {

                if (newStatus == DonationStatus.COLLECTED &&
                    d.getStatus() == DonationStatus.ACCEPTED) {

                    d.updateStatus(newStatus);
                    System.out.println("Status updated to COLLECTED.");
                    return true;
                }

                if (newStatus == DonationStatus.DISTRIBUTED &&
                    d.getStatus() == DonationStatus.COLLECTED) {

                    d.updateStatus(newStatus);
                    System.out.println("Status updated to DISTRIBUTED.");
                    return true;
                }

                System.out.println("Invalid status transition.");
                return false;
            }
        }

        System.out.println("Donation not found under your NGO.");
        return false;
    }

    // Admin views every donation
    public void viewAllDonations() {

        System.out.println("\n===== ALL FOOD DONATIONS =====");

        if (donations.isEmpty()) {
            System.out.println("No donations registered.");
            return;
        }

        for (FoodDonation d : donations) {
            displayDonation(d);
        }
    }

    // Admin donation statistics
    public void displayStatistics() {

        int available = 0;
        int accepted = 0;
        int collected = 0;
        int distributed = 0;

        for (FoodDonation d : donations) {

            switch (d.getStatus()) {
                case AVAILABLE:
                    available++;
                    break;

                case ACCEPTED:
                    accepted++;
                    break;

                case COLLECTED:
                    collected++;
                    break;

                case DISTRIBUTED:
                    distributed++;
                    break;
            }
        }

        System.out.println("\n===== DONATION STATISTICS =====");
        System.out.println("Total donations: " + donations.size());
        System.out.println("Available: " + available);
        System.out.println("Accepted: " + accepted);
        System.out.println("Collected: " + collected);
        System.out.println("Distributed: " + distributed);
    }

    // Admin views registered donors
    public void viewDonors(List<Donor> donors) {

        System.out.println("\n===== REGISTERED DONORS =====");

        if (donors.isEmpty()) {
            System.out.println("No donors registered.");
            return;
        }

        for (Donor d : donors) {
            System.out.println("ID: " + d.getUserId());
            System.out.println("Name: " + d.getName());
            System.out.println("Organization: "
                    + d.getOrganizationName());
            System.out.println("----------------------------");
        }
    }

    // Admin views registered NGOs
    public void viewNGOs(List<NGO> ngos) {

        System.out.println("\n===== REGISTERED NGOs =====");

        if (ngos.isEmpty()) {
            System.out.println("No NGOs registered.");
            return;
        }

        for (NGO n : ngos) {
            System.out.println("ID: " + n.getUserId());
            System.out.println("Contact: " + n.getName());
            System.out.println("NGO Name: " + n.getNgoName());
            System.out.println("----------------------------");
        }
    }
}
