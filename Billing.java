import java.util.*;

class Bill<T> {
    private String itemName;
    private int quantity;
    private T price;

    public Bill(String itemName, int quantity, T price) {
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public T getPrice() {
        return price;
    }

    public double getTotal() {
        return quantity * ((Double) price);
    }

    @Override
    public String toString() {
        return "Item: " + itemName + ", Quantity: " + quantity + ", Price: " + price + ", Total: " + getTotal();
    }
}

public class Billing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Bill<Double>> bills = new ArrayList<>();

        try {
            System.out.print("Enter number of items: ");
            int n = sc.nextInt();
            sc.nextLine();

            for (int i = 0; i < n; i++) {
                System.out.print("Enter Item Name: ");
                String itemName = sc.nextLine();

                System.out.print("Enter Quantity: ");
                int quantity = sc.nextInt();

                System.out.print("Enter Price per Item: ");
                double price = sc.nextDouble();
                sc.nextLine();

                if (quantity <= 0 || price <=0) {
                    throw new IllegalArgumentException("Quantity must be positive and price cannot be negative!");
                }

                bills.add(new Bill<>(itemName, quantity, price));
            }

            double finalAmount = 0;
            for (Bill<Double> bill : bills) {
                finalAmount += bill.getTotal();
            }

            System.out.println("\n--- Final Billing Summary ---");
            for (Bill<Double> bill : bills) {
                System.out.println(bill);
            }
            System.out.println("Final Amount to Pay: " + finalAmount);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input! Please enter numbers where required.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Unexpected error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}