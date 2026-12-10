
package interfaces;

import model.FoodDonation;
import model.NGO;

public interface DonationOperations {

    void addDonation(FoodDonation donation);

    void displayAvailableDonations();

    boolean acceptDonation(int donationId, NGO ngo);
}
