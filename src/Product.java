public class Product {
    private String productName;
    private double productPrice;
    private int code;
    private String category;

    public Product(String productName, double productPrice, int code, String category) {
        this.productName = productName;
        this.productPrice = productPrice;
        this.code = code;
        this.category = category;
    }

    public void printInfo() {
        System.out.println(
                "Product name: " + productName +
                        ", price: " + productPrice + " PLN" +
                        ", category: " + category +
                        ", code: " + code
        );
    }

    public double getPrice () {
        return productPrice;
    }
}