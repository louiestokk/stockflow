import java.math.BigDecimal;

public class Laptop extends Product {
    private int screenSize;

    public Laptop(long id, String name, String sku, BigDecimal purchasePrice, BigDecimal sellingPrice, int quantity, String brand, int screenSize) {
        super(id, name, sku, purchasePrice, sellingPrice, quantity, brand);
        this.screenSize = screenSize;
    }

    @Override
    public void showSoftwareName() {
        super.showSoftwareName();
        System.out.println("Laptop section");
    }

    @Override
    public void printDetails() {
        System.out.println(getBrand() + " " + getName() + " " + screenSize + " screen width");
    }
}

