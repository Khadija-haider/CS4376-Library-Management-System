import java.time.LocalDate;

public class Reservation {

    private String memberID;
    private String itemID;
    private LocalDate reservationDate;
    private String status;

    public Reservation(String memberID, String itemID) {
        this.memberID = memberID;
        this.itemID = itemID;
        this.reservationDate = LocalDate.now();
        this.status = "Waiting";
    }

    public String getMemberID() {
        return memberID;
    }

    public String getItemID() {
        return itemID;
    }

    public LocalDate getReservationDate() {
        return reservationDate;
    }

    public String getStatus() {
        return status;
    }

    public void markReady() {
        status = "Ready";
    }

    public void markCompleted() {
        status = "Completed";
    }
}
