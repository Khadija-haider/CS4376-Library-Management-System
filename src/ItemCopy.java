public class ItemCopy {

    private String copyID;
    private String availabilityStatus;

    public ItemCopy(String copyID) {
        this.copyID = copyID;
        this.availabilityStatus = "Available";
    }

    public String getCopyID() {
        return copyID;
    }

    public String getAvailabilityStatus() {
        return availabilityStatus;
    }

    public boolean isAvailable() {
        return availabilityStatus.equals("Available");
    }

    public void markCheckedOut() {
        availabilityStatus = "In Use";
    }

    public void markAvailable() {
        availabilityStatus = "Available";
    }

    public void markReserved() {
        availabilityStatus = "Reserved";
    }
}
