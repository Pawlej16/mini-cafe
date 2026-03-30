public class Main {
    public static void main(String[] args) {
        Product m1 = new Product("C-01", "Espresso", 9.0, "coffee");
        Product m2 = new Product("C-02", "Cappuccino", 13.5, "coffee");
        Product m3 = new Product("D-01", "Cheesecake", 16.0, "dessert");

        Customer customer = new Customer(100, "Julia", "Mazur", "j.mazur@mail.pl");

        Order order = new Order(customer);
        order.addItem(m1);
        order.addItem(m2);
        order.addItem(m3);

        System.out.println(customer);
        System.out.println(order);
        System.out.println("Total value: " + order.calculateTotal());
        System.out.println("Number of items: " + order.countItems());
        System.out.println("Number of products created in the system: " + Product.getProductCount());

        Product espressoCopy = new Product("C-01", "Espresso duplicate", 9.0, "coffee");
        System.out.println("Are the products equal? " + m1.equals(espressoCopy));

        order.markAsPaid();
        System.out.println(order);
    }
}