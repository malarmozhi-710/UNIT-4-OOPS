import java.util.HashMap;

class InventoryException extends Exception {
    public InventoryException(String message) {
        super(message);
    }
}

class Inventory {

    HashMap<String, Integer> stock = new HashMap<>();

    void addItem(String item, int quantity) throws InventoryException {

        if (quantity <= 0) {
            throw new InventoryException("Quantity must be greater than zero");
        }

        if (stock.containsKey(item)) {
            stock.put(item, stock.get(item) + quantity);
        } else {
            stock.put(item, quantity);
        }

        System.out.println(quantity + " units of " + item + " added.");
    }

    void removeItem(String item, int quantity) throws InventoryException {

        if (!stock.containsKey(item)) {
            throw new InventoryException("Item not found in inventory");
        }

        int currentQty = stock.get(item);

        if (quantity > currentQty) {
            throw new InventoryException("Not enough stock");
        }

        stock.put(item, currentQty - quantity);

        System.out.println(quantity + " units of " + item + " removed.");
    }

    void displayStock() {

        System.out.println("\nCurrent Inventory:");

        for (String item : stock.keySet()) {
            System.out.println(item + " : " + stock.get(item));
        }
    }
}

public class InventorySystem {

    public static void main(String[] args) {

        Inventory inventory = new Inventory();

        try {

            inventory.addItem("Laptop", 10);
            inventory.addItem("Mouse", 25);
            inventory.addItem("Keyboard", 15);

            inventory.displayStock();

            inventory.removeItem("Mouse", 5);
            inventory.removeItem("Laptop", 12);

        }

        catch (InventoryException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nFinal Inventory:");
        inventory.displayStock();
    }
}