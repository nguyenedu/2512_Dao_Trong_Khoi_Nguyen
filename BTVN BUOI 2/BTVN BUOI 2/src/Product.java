import java.util.PrimitiveIterator;

public class Product {
    String productName;
    double price;
    int quantity;

    public Product(String productName, double price, int quantity) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }
    public static void main(String[] args) {
        Product p = new Product("Laptop", 1200.00, 5);

        double discount;

        discount = (p.quantity > 10) ? 0.1 : 0.05;

        double total = (p.price * p.quantity) * (1 - discount);

        System.out.println("San Pham " + p.productName + " - Tong tien: " + total);
    }
}
