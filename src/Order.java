import java.util.ArrayList;

public class Order {

    private int orderNumber;
    private Customer customer;
    private ArrayList<Product> items;
    private boolean paid;

    private static int nextOrderNumber = 1;

    public Order(Customer customer) {
        this.customer = customer;
        this.items = new ArrayList<>();
        this.paid = false;
        this.orderNumber = nextOrderNumber++;
    }

    public void addItem(Product item) {
        if (item != null) {
            items.add(item);
        }
    }

    public int countItems() {
        return items.size();
    }

    public double calculateTotal() {
        double sum = 0.0;
        for (Product item : items) {
            sum += item.getPrice();
        }
        return sum;
    }

    public void markAsPaid() {
        this.paid = true;
    }

    public static int getNextOrderNumber() {
        return nextOrderNumber;
    }

    public String toString() {
        return "Order #" + orderNumber +
                "\nCustomer: " + customer.getFullData() +
                "\nItems: " + items +
                "\nPaid: " + (paid ? "YES" : "NO");
    }
}