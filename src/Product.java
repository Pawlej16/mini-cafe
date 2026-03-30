public class Product {
    private String productName;
    private double productPrice;
    private String code;
    private String category;
    private static int productCount;

    public Product(String code, String productName, double productPrice, String category) {
        this.productName = productName;
        this.productPrice = productPrice;
        this.code = code;
        this.category = category;
        productCount++;
    }

    public static int getProductCount(){
        return productCount;
    }

    public String toString() {
        return "\nProduct name: " + productName +
                "\nPrice: " + productPrice + " PLN" +
                "\nCategory: " + category +
                "\nCode: " + code +
                "\n-----------------";
    }

    public double getPrice () {
        return productPrice;
    }
}