package surya.product2;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Product {

    @Value("201")
    private int orderId;

    @Value("Surya")
    private String customerName;

    @Value("biscuit")
    private String product;

    @Value("8")
    private int quantity;

    public void display() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Product: " + product);
        System.out.println("Quantity: " + quantity);
    }
}