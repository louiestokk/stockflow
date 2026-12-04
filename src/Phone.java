import java.math.BigDecimal;

public class Phone extends Product {
    private int model;

    public Phone(long id, String name, String sku, BigDecimal purchasePrice,
                 BigDecimal sellingPrice, int quantity, String brand, int model) {
        super(id, name, sku, purchasePrice, sellingPrice, quantity, brand);
        if (model <= 0) {
            throw new IllegalArgumentException("Phone model must be greater than zero.");
        }
        this.model = model;
        registerProduct();
         // Metod: Product.java ökar inte längre räknaren i baskonstruktorn. I stället registrerar Phone.java produkten först efter att dess egna fält har validerats.
    }

    public int getModel() {
        return model;
    }

    public void setModel(int model) {
        if (model <= 0) {
            throw new IllegalArgumentException("Phone model must be greater than zero.");
        }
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
