import java.util.ArrayList;

public class Member {

    private String memberID;
    private String name;
    private boolean active;
    private double unpaidFees;
    private ArrayList<BorrowingTransaction> loans;
    private ArrayList<Reservation> reservations;

    public Member(String memberID, String name) {
        this.memberID = memberID;
        this.name = name;
        this.active = true;
        this.unpaidFees = 0.0;
        this.loans = new ArrayList<>();
        this.reservations = new ArrayList<>();
    }

    public boolean hasOverdueLoans() {
        for (BorrowingTransaction loan : loans) {
            if (loan.isOverdue()) {
                return true;
            }
        }
        return false;
    }

    public boolean canBorrow() {
        int activeLoans = 0;

        for (BorrowingTransaction loan : loans) {
            if (loan.getStatus().equals("Active")) {
                activeLoans++;
            }
        }

        return active && activeLoans < 5 && !hasOverdueLoans();
    }

    public BorrowingTransaction createLoan(String itemID,
                                            ItemCopy copy) {
        BorrowingTransaction loan =
            new BorrowingTransaction(memberID, itemID, copy);

        loans.add(loan);
        return loan;
    }

    public BorrowingTransaction findActiveLoan(String itemID) {
        for (BorrowingTransaction loan : loans) {
            if (loan.getItemID().equals(itemID) &&
                loan.getStatus().equals("Active")) {
                return loan;
            }
        }
        return null;
    }

    public void addReservation(Reservation reservation) {
        reservations.add(reservation);
    }

    public boolean hasActiveReservation(String itemID) {
        for (Reservation reservation : reservations) {
            if (reservation.getItemID().equals(itemID) &&
                !reservation.getStatus().equals("Completed")) {
                return true;
            }
        }
        return false;
    }

    public void addFee(double fee) {
        unpaidFees += fee;
    }

    public String getMemberID() {
        return memberID;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public double getUnpaidFees() {
        return unpaidFees;
    }
}
