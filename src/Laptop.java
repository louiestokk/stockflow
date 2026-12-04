import java.math.BigDecimal;

public class Laptop extends Product {
    private int screenSize;

    public Laptop(long id, String name, String sku, BigDecimal purchasePrice, BigDecimal sellingPrice, int quantity, String brand, int screenSize) {
        super(id, name, sku, purchasePrice, sellingPrice, quantity, brand);
        if (screenSize <= 0) {
            throw new IllegalArgumentException("Screen size must be greater than zero.");
        }
        this.screenSize = screenSize;
        registerProduct();
          // Metod: Product.java ökar inte längre räknaren i baskonstruktorn. I stället registrerar Laptop.java produkten först efter att dess egna fält har validerats.
    }

    public int getScreenSize() {
        return screenSize;
    }

    public void setScreenSize(int screenSize) {
        if (screenSize <= 0) {
            throw new IllegalArgumentException("Screen size must be greater than zero.");
        }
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

