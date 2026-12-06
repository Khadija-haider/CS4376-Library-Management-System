import java.util.ArrayList;

public class LibraryController {

    private MemberRegistry memberRegistry;
    private Catalog catalog;

    public LibraryController(MemberRegistry memberRegistry,
                             Catalog catalog) {
        this.memberRegistry = memberRegistry;
        this.catalog = catalog;
    }

    public String borrowItem(String memberID, String itemID) {

        Member member = memberRegistry.getMember(memberID);
        Item item = catalog.findItem(itemID);

        if (member == null || !member.isActive()) {
            return "Invalid library member.";
        }

        if (item == null) {
            return "Item not found.";
        }

        if (!member.canBorrow()) {
            return "Member is not eligible to borrow.";
        }

        Reservation reservation =
            item.getReadyReservation(memberID);

        ItemCopy copy;

        if (reservation != null) {
            copy = item.getReservedCopy();
        } else {
            copy = item.getAvailableCopy();
        }

        if (copy == null) {
            return "Item unavailable. Please make a reservation.";
        }

        BorrowingTransaction loan =
            member.createLoan(itemID, copy);

        copy.markCheckedOut();

        if (reservation != null) {
            reservation.markCompleted();
        }

        return "Item borrowed successfully. Due date: "
                + loan.getDueDate();
    }

    public String returnItem(String memberID, String itemID) {

        Member member = memberRegistry.getMember(memberID);
        Item item = catalog.findItem(itemID);

        if (member == null || item == null) {
            return "Invalid member or item.";
        }

        BorrowingTransaction loan =
            member.findActiveLoan(itemID);

        if (loan == null) {
            return "No active loan found.";
        }

        ItemCopy copy = loan.getItemCopy();

        if (!copy.getAvailabilityStatus().equals("In Use")) {
            return "Invalid copy status.";
        }

        loan.markReturned();
        member.addFee(loan.getLateFee());

        Reservation nextReservation =
            item.getNextReservation();

        if (nextReservation != null) {
            nextReservation.markReady();
            copy.markReserved();
        } else {
            copy.markAvailable();
        }

        return "Item returned successfully. Late fee: $"
                + loan.getLateFee();
    }

    public String reserveItem(String memberID, String itemID) {

        Member member = memberRegistry.getMember(memberID);
        Item item = catalog.findItem(itemID);

        if (member == null || !member.isActive()) {
            return "Invalid library member.";
        }

        if (item == null) {
            return "Item not found.";
        }

        if (!member.canBorrow()) {
            return "Member is not eligible to reserve.";
        }

        if (item.getAvailableCount() > 0) {
            return "Item is available for borrowing.";
        }

        if (member.hasActiveReservation(itemID)) {
            return "Member already has a reservation.";
        }

        Reservation reservation =
            item.createReservation(memberID);

        member.addReservation(reservation);

        return "Reservation created successfully.";
    }

    public ArrayList<Item> searchItems(String criteria) {
        return catalog.search(criteria);
    }

    public ArrayList<Item> searchCatalog(String criteria) {
        return searchItems(criteria);
    }
}
