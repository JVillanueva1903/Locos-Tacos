public class OrderScreen {

    private Order order;

    public OrderScreen() {
        order = new Order();
    }

    public void displayHomeScreen() {
        System.out.println("=== Welcome to Locos Tacos ===");
        System.out.println("1. Start New Order");
        System.out.println("2. Exit");
    }

    public void displayOrderScreen() {
        System.out.println("\n=== Order Menu ===");
        System.out.println("1. Add Taco");
        System.out.println("2. Add Drink");
        System.out.println("3. Add Chips and Salsa");
        System.out.println("4. Checkout");
        System.out.println("5. Cancel Order");
    }

    public void addTaco() {
        System.out.println("Adding a taco to the order...");

        Taco taco = new Taco(
                "Soft Shell",
                "Regular",
                false
        );

        order.addTaco(taco);

        System.out.println("Taco added successfully.");
    }

    public void addDrink() {
        System.out.println("Adding a drink to the order...");

        Drink drink = new Drink(
                "Medium",
                "Cola"
        );

        order.addDrink(drink);

        System.out.println("Drink added successfully.");
    }

    public void addChipsAndSalsa() {
        System.out.println("Adding chips and salsa to the order...");

        ChipsAndSalsa chipsAndSalsa =
                new ChipsAndSalsa("Mild");

        order.addChipsAndSalsa(chipsAndSalsa);

        System.out.println("Chips and salsa added successfully.");
    }

    public void checkout() {
        System.out.println("\n=== Checkout ===");

        order.displayOrder();

        System.out.println("Thank you for choosing Locos Tacos!");
    }

    public void cancelOrder() {
        order = new Order();

        System.out.println("Order cancelled.");
    }
}