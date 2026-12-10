
package model;

public class FoodDonation {

    private int donationId;
    private String foodName;
    private int quantity;
    private Donor donor;
    private NGO acceptedBy;
    private DonationStatus status;

    public FoodDonation(int donationId, String foodName,
                        int quantity, Donor donor) {

        this.donationId = donationId;
        this.foodName = foodName;
        this.quantity = quantity;
        this.donor = donor;
        this.status = DonationStatus.AVAILABLE;
    }

    public int getDonationId() {
        return donationId;
    }

    public String getFoodName() {
        return foodName;
    }

    public int getQuantity() {
        return quantity;
    }

    public Donor getDonor() {
        return donor;
    }

    public NGO getAcceptedBy() {
        return acceptedBy;
    }

    public DonationStatus getStatus() {
        return status;
    }

    public void acceptDonation(NGO ngo) {
        this.acceptedBy = ngo;
        this.status = DonationStatus.ACCEPTED;
    }

    public void updateStatus(DonationStatus status) {
        this.status = status;
    }
}
