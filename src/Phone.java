import java.math.BigDecimal;

public class Phone extends Product {
    private int model;

    public Phone(long id, String name, String sku, BigDecimal purchasePrice, BigDecimal sellingPrice, int quantity,String brand, int model) {
        super(id, name, sku, purchasePrice, sellingPrice, quantity, brand);
        this.model = model;
    }

    @Override
    public void showSoftwareName() {
        super.showSoftwareName();
        System.out.println("Phones section");
    }

    @Override
    public void printDetails() {
        System.out.println(getBrand() + " " + getName() + " " + model + " model");
    }
}
