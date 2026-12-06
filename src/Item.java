import java.util.ArrayList;

public class Item {

    private String itemID;
    private String title;
    private String author;
    private String itemType;
    private ArrayList<ItemCopy> copies;
    private ArrayList<Reservation> reservations;

    public Item(String itemID, String title,
                String author, String itemType) {

        this.itemID = itemID;
        this.title = title;
        this.author = author;
        this.itemType = itemType;
        this.copies = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public void addCopy(ItemCopy copy) {
        copies.add(copy);
    }

    public ItemCopy getAvailableCopy() {
        for (ItemCopy copy : copies) {
            if (copy.isAvailable()) {
                return copy;
            }
        }
        return null;
    }

    public int getAvailableCount() {
        int count = 0;

        for (ItemCopy copy : copies) {
            if (copy.isAvailable()) {
                count++;
            }
        }

        return count;
    }

    public Reservation createReservation(String memberID) {
        Reservation reservation =
            new Reservation(memberID, itemID);

        reservations.add(reservation);
        return reservation;
    }

    public Reservation getNextReservation() {
        for (Reservation reservation : reservations) {
            if (reservation.getStatus().equals("Waiting")) {
                return reservation;
            }
        }
        return null;
    }

    public Reservation getReadyReservation(String memberID) {
        for (Reservation reservation : reservations) {
            if (reservation.getMemberID().equals(memberID)
                && reservation.getStatus().equals("Ready")) {
                return reservation;
            }
        }
        return null;
    }

    public ItemCopy getReservedCopy() {
        for (ItemCopy copy : copies) {
            if (copy.getAvailabilityStatus().equals("Reserved")) {
                return copy;
            }
        }
        return null;
    }

    public String getItemID() {
        return itemID;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getItemType() {
        return itemType;
    }
}
