import java.math.BigDecimal;

public class Airfryer extends Product{
    private double volume;
    public Airfryer(long id, String name, String sku, BigDecimal purchasePrice, BigDecimal sellingPrice, int quantity, String brand,double volume) {
        super(id, name, sku, purchasePrice, sellingPrice, quantity, brand);
        this.volume = volume;
    }

    @Override
    public void showSoftwareName() {
        super.showSoftwareName();
        System.out.println("Airfryer section");
    }

    @Override
    public void printDetails() {
        System.out.println(getBrand() + " " + getName() + " " + volume + " liter");
    }
}
