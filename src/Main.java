import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            Product macbookPro = new Laptop(
                    1, "MacBook Pro", "MAC-001",
                    new BigDecimal("1200.00"), new BigDecimal("1600.00"),
                    15, "Apple", 16);
            Product iPhone = new Phone(
                    2, "iPhone", "IPH-002",
                    new BigDecimal("500.00"), new BigDecimal("750.00"),
                    20, "Apple", 18);
            Product airfryer3000 = new Airfryer(
                    3, "Airfryer 3000", "AIR-003",
                    new BigDecimal("60.00"), new BigDecimal("99.00"),
                    10, "Philips", 6.2);
            List<Product> products = new ArrayList<>();
            products.add(macbookPro);
            products.add(iPhone);
            products.add(airfryer3000);

            for (Product product : products) {
                product.showSoftwareName();
                inventoryCheck(product);
                product.printDetails();
                System.out.println("...........................");

            }

            System.out.println("Inventory total number of products: " + Product.getNumProducts());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void inventoryCheck(Product product) {
        System.out.println(product.getProductInfo());
    }
}
