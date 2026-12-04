import java.math.BigDecimal;

public abstract class Product {
    private static final String NAME = "StockFlow";
    private static int numProducts = 0;
    private final long id;
    private String name;
    private String sku;
    private BigDecimal purchasePrice;
    private BigDecimal sellingPrice;
    private int quantity;
    private String brand;

    public Product(long id, String name, String sku, BigDecimal purchasePrice,
                   BigDecimal sellingPrice, int quantity, String brand) {
        if (id <= 0) {
            throw new IllegalArgumentException("Product ID must be greater than zero.");
        }
        this.id = id;
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        this.name = name;
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("Product SKU cannot be empty.");
        }
        this.sku = sku;
        if (purchasePrice == null || purchasePrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Purchase price cannot be negative or null.");
        }
        this.purchasePrice = purchasePrice;
        if (sellingPrice == null || sellingPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Selling price cannot be negative or null.");
        }
        this.sellingPrice = sellingPrice;
        if (quantity < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        this.quantity = quantity;
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Product brand cannot be empty.");
        }
        this.brand = brand;
    }

    public static String getSoftwareName() {
        return NAME;
    }

    public long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSku() {
        return sku;
    }

    public BigDecimal getPurchasePrice() {
        return purchasePrice;
    }

    public BigDecimal getSellingPrice() {
        return sellingPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public static int getNumProducts() {
        return numProducts;
    }

    protected final void registerProduct() {
        numProducts += 1;
    }
    // Jag skapade denna metod för att: tidigare så hade vi i konstruktorn numProducts += 1;
    // Så numProducts ökades innan underklassen validerar sina egna fält. Om till exempel en laptop skapas med ogiltig skärmstorlek kastas ett undantag, men räknaren hade redan ökat.
    // Fix: Product.java ökar inte längre räknaren i baskonstruktorn. I stället registrerar Laptop.java, Phone.java och Airfryer.java produkten först efter att deras egna fält har validerats.
    // Jag använder protected för att göra metoden åtkomlig inuti klassen, från klasser i samma package och från underklasser, även i andra packages.
    // Och jag har använt final för att underklasserna inte skall kunna skriva över metoden.

    public String getBrand() {
        return brand;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        this.name = name;
    }

    public void setSku(String sku) {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("Product SKU cannot be empty.");
        }
        this.sku = sku;
    }

    public void setPurchasePrice(BigDecimal purchasePrice) {
        if (purchasePrice == null || purchasePrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Purchase price cannot be negative or null.");
        }
        this.purchasePrice = purchasePrice;
    }

    public void setSellingPrice(BigDecimal sellingPrice) {
        if (sellingPrice == null || sellingPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Selling price cannot be negative or null.");
        }
        this.sellingPrice = sellingPrice;
    }

    public void setBrand(String brand) {
        if (brand == null || brand.isBlank()) {
            throw new IllegalArgumentException("Product brand cannot be empty.");
        }
        this.brand = brand;
    }

    public void addStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
        if (amount > Integer.MAX_VALUE - quantity) {
            throw new IllegalArgumentException("Stock quantity would exceed the supported maximum.");
        }
        quantity += amount;
    }

    public void removeStock(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        } else if (amount > quantity) {
            throw new IllegalArgumentException("Insufficient stock balance.");
        } else {
            quantity -= amount;
        }
    }

    public String getProductInfo() {
        return "Product Information" + "\n"
                + "_________________" + "\n"
                + "Product: " + name + "\n"
                + "ID: " + id + "\n"
                + "SKU: " + sku + "\n"
                + "Purchase price: " + purchasePrice + "\n"
                + "Selling price: " + sellingPrice + "\n"
                + "Quantity: " + quantity;
    }

    public void showSoftwareName() {
        System.out.println(NAME);
    }

   
    public abstract void printDetails();
}
