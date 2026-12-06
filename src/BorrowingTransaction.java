import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class BorrowingTransaction {

    private String memberID;
    private String itemID;
    private ItemCopy itemCopy;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double lateFee;
    private String status;

    public BorrowingTransaction(String memberID, String itemID,
                                ItemCopy itemCopy) {
        this.memberID = memberID;
        this.itemID = itemID;
        this.itemCopy = itemCopy;
        this.borrowDate = LocalDate.now();
        this.dueDate = calcDueDate();
        this.returnDate = null;
        this.lateFee = 0.0;
        this.status = "Active";
    }

    public LocalDate calcDueDate() {
        return borrowDate.plusDays(14);
    }

    public double calcLateFee() {
        if (returnDate != null && returnDate.isAfter(dueDate)) {
            long lateDays = ChronoUnit.DAYS.between(dueDate, returnDate);
            return lateDays * 0.50;
        }
        return 0.0;
    }

    public void markReturned() {
        returnDate = LocalDate.now();
        lateFee = calcLateFee();
        status = "Completed";
    }

    public boolean isOverdue() {
        return status.equals("Active") &&
               LocalDate.now().isAfter(dueDate);
    }

    public String getMemberID() {
        return memberID;
    }

    public String getItemID() {
        return itemID;
    }

    public ItemCopy getItemCopy() {
        return itemCopy;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public double getLateFee() {
        return lateFee;
    }

    public String getStatus() {
        return status;
    }
}
