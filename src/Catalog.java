import java.util.ArrayList;
import java.util.Locale;

public class Catalog {

    private ArrayList<Item> items;

    public Catalog() {
        items = new ArrayList<>();
    }

    public void addItem(Item item) {
        items.add(item);
    }

    public Item findItem(String itemID) {
        for (Item item : items) {
            if (item.getItemID().equals(itemID)) {
                return item;
            }
        }
        return null;
    }

    public ArrayList<Item> search(String criteria) {
        ArrayList<Item> results = new ArrayList<>();

        if (criteria == null || criteria.trim().isEmpty()) {
            return results;
        }

        criteria = criteria.trim().toLowerCase(Locale.ROOT);

        for (Item item : items) {
            if (item.getTitle().toLowerCase(Locale.ROOT).contains(criteria)
                || item.getAuthor().toLowerCase(Locale.ROOT).contains(criteria)
                || item.getItemType().toLowerCase(Locale.ROOT).contains(criteria)
                || item.getItemID().toLowerCase(Locale.ROOT).contains(criteria)) {

                results.add(item);
            }
        }

        return results;
    }
}
