import java.math.BigDecimal;

public class Airfryer extends Product{
    private double volume;

    public Airfryer(long id, String name, String sku, BigDecimal purchasePrice,
                    BigDecimal sellingPrice, int quantity, String brand, double volume) {
        super(id, name, sku, purchasePrice, sellingPrice, quantity, brand);
        if (volume <= 0 || !Double.isFinite(volume)) {
            throw new IllegalArgumentException("Air fryer volume must be a positive number.");
        }
        this.volume = volume;
        registerProduct();
          // Metod: Product.java ökar inte längre räknaren i baskonstruktorn. I stället registrerar Airfryer.java produkten först efter att dess egna fält har validerats.
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        if (volume <= 0 || !Double.isFinite(volume)) {
            throw new IllegalArgumentException("Air fryer volume must be a positive number.");
        }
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
