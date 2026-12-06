import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Set up the library
        MemberRegistry registry = new MemberRegistry();
        Catalog catalog = new Catalog();

        LibraryController controller =
            new LibraryController(registry, catalog);

        // Create library members
        Member member1 = new Member("M001", "John");
        Member member2 = new Member("M002", "Sarah");

        registry.addMember(member1);
        registry.addMember(member2);

        // Create library items and copies
        Item book1 = new Item("B001", "Software Engineering",
                              "Ian Sommerville", "Book");

        Item book2 = new Item("B002", "Clean Code",
                              "Robert Martin", "Book");

        book1.addCopy(new ItemCopy("C001"));
        book2.addCopy(new ItemCopy("C002"));

        catalog.addItem(book1);
        catalog.addItem(book2);

        System.out.println("LIBRARY MANAGEMENT SYSTEM");
        System.out.println("=========================");

        // Test 1: Search catalog
        System.out.println("\n1. Search Catalog");

        ArrayList<Item> results =
            controller.searchItems("Software");

        if (results.isEmpty()) {
            System.out.println("No matching items found.");
        }

        for (Item item : results) {
            System.out.println("Title: " + item.getTitle());
            System.out.println("Author: " + item.getAuthor());
            System.out.println("Available copies: "
                               + item.getAvailableCount());
        }

        // Test 2: Borrow an item
        System.out.println("\n2. Borrow Item");
        System.out.println(
            controller.borrowItem("M001", "B001"));

        // Test 3: Attempt to borrow unavailable item
        System.out.println("\n3. Borrow Unavailable Item");
        System.out.println(
            controller.borrowItem("M002", "B001"));

        // Test 4: Reserve unavailable item
        System.out.println("\n4. Reserve Item");
        System.out.println(
            controller.reserveItem("M002", "B001"));

        // Test 5: Return borrowed item
        System.out.println("\n5. Return Item");
        System.out.println(
            controller.returnItem("M001", "B001"));

        // Test 6: Borrow reserved item
        System.out.println("\n6. Borrow Reserved Item");
        System.out.println(
            controller.borrowItem("M002", "B001"));

        // Test 7: Invalid member
        System.out.println("\n7. Invalid Member");
        System.out.println(
            controller.borrowItem("M999", "B002"));

        // Test 8: Return item without active loan
        System.out.println("\n8. Invalid Return");
        System.out.println(
            controller.returnItem("M001", "B002"));

        System.out.println("\nDemonstration completed.");
    }
}
