# StockFlow

StockFlow is a Java console-based inventory management system. It manages product and stock data and demonstrates object-oriented principles such as inheritance, polymorphism, abstract classes, validation, and use of `BigDecimal` for monetary values.

The current version includes a product base model and three product types: laptops, phones, and air fryers.

## Current Features

- Create laptop, phone, and air fryer products
- Store ID, name, SKU, purchase price, selling price, quantity, and brand
- Validate positive IDs, required text fields, non-negative prices and quantities, and product-specific attributes
- Validate values passed to product setters
- Add stock to a product
- Prevent stock additions from exceeding the supported maximum quantity
- Remove stock without allowing a negative balance
- Display product information and product-specific details
- Count successfully constructed product instances

## Project Structure

```text
src/
  Main.java       Application entry point and sample inventory
  Product.java    Abstract base class for all products
  Laptop.java     Laptop implementation
  Phone.java      Phone implementation
  Airfryer.java   Air fryer implementation
```

## Requirements

- Java JDK 11 or newer
- IntelliJ IDEA or another Java IDE

## Run the Application

### IntelliJ IDEA

1. Open the `StockFlow` project.
2. Open `src/Main.java`.
3. Run the `Main` class.

### Command Line

From the repository root, compile and run the application:

```powershell
javac -d out src/*.java
java -cp out Main
```

## Example Output

```text
StockFlow
Laptop section
Product Information
_________________
Product: MacBook Pro
ID: 1
SKU: MAC-001
Purchase price: 1200.00
Selling price: 1600.00
Quantity: 15
Apple MacBook Pro 16 screen width
...........................
StockFlow
Phones section
Product Information
_________________
Product: iPhone
ID: 2
SKU: IPH-002
Purchase price: 500.00
Selling price: 750.00
Quantity: 20
Apple iPhone 18 model
...........................
StockFlow
Airfryer section
Product Information
_________________
Product: Airfryer 3000
ID: 3
SKU: AIR-003
Purchase price: 60.00
Selling price: 99.00
Quantity: 10
Philips Airfryer 3000 6.2 liter
...........................
Inventory total number of products: 3
```

> Output may differ if the sample data or product details are changed.

# Sprint 1

## Sprint Goal

Deliver a reliable in-memory product model that allows the application to create, validate, inspect, and update the stock for laptops, phones, and air fryers. The sprint is successful when the core domain classes are demonstrable through the console and invalid product or stock operations are handled clearly.

## Sprint Scope

**Included**

- Product and product-category domain models
- Constructor validation
- Stock increase and decrease operations
- Console presentation of inventory data
- Product instance counting

**Deferred**

- File or database persistence
- Interactive inventory menus
- Search, sorting, and filtering
- A graphical user interface
- Automated test suite

## Product Backlog

### US-01: Create a product

**As a** stock manager,  
**I want** to create a product with identity, price, quantity, and brand information,  
**so that** inventory items have consistent and complete data.

**Acceptance Criteria**

- A product can be created as a laptop, phone, or air fryer.
- ID, name, SKU, purchase price, selling price, quantity, and brand are retained.
- ID must be positive.
- Name, SKU, and brand cannot be empty or blank.
- Purchase price and selling price cannot be negative or `null`.
- Quantity cannot be negative.
- Laptop screen size and phone model must be positive.
- Air fryer volume must be positive and finite.
- Setters reject invalid values.
- Invalid constructor values throw `IllegalArgumentException`.

**Primary implementation:** `Product`

**Status:** Done

---

### US-02: Use correct money values

**As a** stock manager,  
**I want** product prices represented with `BigDecimal`,  
**so that** monetary values are stored and compared safely.

**Acceptance Criteria**

- Purchase and selling prices use `BigDecimal`.
- The application does not use floating-point types for currency values.
- Negative prices are rejected during product creation.

**Primary implementation:** `Product`, `Laptop`, `Phone`, `Airfryer`

**Status:** Done

---

### US-03: View product information

**As a** stock manager,  
**I want** to view a product's details,  
**so that** I can check the inventory without inspecting the source code.

**Acceptance Criteria**

- `getProductInfo()` includes product name, ID, SKU, purchase price, selling price, and quantity.
- Laptop details include brand and screen size.
- Phone details include brand and model.
- Air fryer details include brand and volume.
- The application prints each sample product and separates each inventory entry clearly.

**Primary implementation:** `getProductInfo()`, `Laptop.printDetails()`, `Phone.printDetails()`, `Airfryer.printDetails()`

**Status:** Done

---

### US-04: Add stock

**As a** stock manager,  
**I want** to add a positive amount of stock,  
**so that** inventory quantity reflects new deliveries.

**Acceptance Criteria**

- `addStock(amount)` increases the product quantity.
- An amount of zero or less throws `IllegalArgumentException`.
- An addition that would exceed the supported maximum quantity throws `IllegalArgumentException`.
- Existing quantity is preserved when the amount is invalid.

**Primary implementation:** `Product.addStock(int)`

**Status:** Done

---

### US-05: Remove stock

**As a** stock manager,  
**I want** to remove stock safely,  
**so that** a product cannot have a negative quantity.

**Acceptance Criteria**

- `removeStock(amount)` decreases the product quantity.
- An amount of zero or less throws `IllegalArgumentException`.
- An amount above the available quantity throws `IllegalArgumentException` with an insufficient-stock message.
- Existing quantity is preserved when the amount is invalid.

**Primary implementation:** `Product.removeStock(int)`

**Status:** Done

---

### US-06: Display the software and category

**As a** application user,  
**I want** to see the application name and product category,  
**so that** the console output provides clear context.

**Acceptance Criteria**

- The application name is displayed as `StockFlow`.
- A laptop is identified in the `Laptop section`.
- A phone is identified in the `Phones section`.
- An air fryer is identified in the `Airfryer section`.
- Category output does not replace the base software name output.

**Primary implementation:** `Product.showSoftwareName()`, `Laptop.showSoftwareName()`, `Phone.showSoftwareName()`, `Airfryer.showSoftwareName()`

**Status:** Done

---

### US-07: Count created products

**As a** stock manager,  
**I want** to know how many products have been created during the application run,  
**so that** I can verify the size of the in-memory inventory.

**Acceptance Criteria**

- `getNumProducts()` returns the number of successfully constructed product instances.
- The value is incremented once for each new laptop, phone, or air fryer.
- The count is displayed after the sample products are printed.

**Primary implementation:** `Product.getNumProducts()`

**Status:** Done

---

### US-08: Run an inventory demo

**As a** developer,  
**I want** a runnable console demo,  
**so that** I can verify the domain model and expected behavior quickly.

**Acceptance Criteria**

- `Main.main(String[])` creates at least one laptop, one phone, and one air fryer.
- All products are stored in a `List<Product>`.
- The application calls category output, inventory checks, and product details for each item.
- Constructor and validation errors are caught and presented with a readable message.

**Primary implementation:** `Main`

**Status:** Done

## Proposed Next Sprint

These stories are not implemented in the current version and should be prioritized in the next sprint.

| Priority | User Story | Outcome |
|---|---|---|
| High | Persist inventory | Save and load products between application runs |
| High | Search for a product | Find a product by ID or SKU |
| Medium | Update product information | Change editable product fields safely |
| Medium | Validate selling price | Prevent a selling price below the purchase price if required by the business |
| Medium | Add automated tests | Verify validation and stock operations consistently |
| Low | Provide an interactive menu | Let users manage inventory at runtime |

## Definition of Done

A sprint item is done when:

- The implementation satisfies its acceptance criteria.
- The code compiles without warnings or errors in the project environment.
- Invalid inputs are handled with clear `IllegalArgumentException` messages.
- Code is placed in the appropriate class and follows existing naming conventions.
- The feature is demonstrated in `Main` or covered by a test.
- The Pull Request is reviewed and merged into the main branch.
- The README is updated when setup or behavior changes.

## Validation and Quality

No automated test framework is configured yet. Until tests are added, validate changes by:

1. Compiling all Java source files.
2. Running `Main`.
3. Reviewing the console output.
4. Testing stock additions and removals, including zero, negative, and insufficient-stock values.

## Svar på examen frågorna
1. Se ovan "Run the Application" och "Example Output"
2. Jag hade inga direkt fel mer än att jag inte fick värdet på volume för Airfryer objectet för jag glömde lägga till this.volume = volume; i konstruktion och hur jag löset det var att jag läste av vad jag fick för värde i consolen vilket inte var det värde jag passade in när jag skapade objectet så jag gick in i Airfryer filen och kunde snabbt identifier orsaken.
3. Jag tog hjälp av sidan Stack Overflow för att lära mig hur vi skapar en array och hur vi lägger till object till arrayn. Jag är van att använda just Stack Overflow vilket jag föredrar före AI när jag skall lära mig nya saker så att jag verkligen får en ärlig chans att lära mig det och implementera det själv. Det som jag använt AI till är att få feedback på hur jag kan  skriva bättre commit meddelanden, att ge mig feedback på min kod och sedan förklara för mig mer om hur protected används och ge mig exempel på hur vi använder den. Jag lärde mig mycket av att refaktor tidigare kod där vi ökade numProducts += 1; i Product.java i konstruktion till en metod registerProduct() som anropas i underklassernas konstruktor. Se noteringar jag lagt i filerna om just detta.  
4. Ny sort (Airfryer): Jag lade till två rader i `Main`:

   ```java
   Product airfryer3000 = new Airfryer(3, "Airfryer 3000", "AIR-003",
           new BigDecimal("60.00"), new BigDecimal("99.00"), 10, "Philips", 6.2);
   products.add(airfryer3000);
   ```

   På första raden skapar jag ett nytt `Airfryer`-objekt och sparar det i en variabel av typen `Product`. På andra raden lägger jag till objektet i listan `products`, så att det kan hanteras tillsammans med de andra produkterna. Jag använder en lista (`List<Product>`), inte en array.

   Jag behövde inte ändra något i `Product` eller i de andra produktklasserna eftersom `Airfryer` redan ärver från `Product` och har sin egen implementation av `printDetails()` och `showSoftwareName()`. Därför kan `Main` använda samma lista och samma loop för alla produkttyper. När loopen kommer till airfryern anropas dess egna metoder automatiskt, så rätt kategori och airfryer-detaljer skrivs ut. Det här fungerar tack vare arv och polymorfism.