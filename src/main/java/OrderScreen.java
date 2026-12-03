import java.math.BigDecimal;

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

        Taco taco = new Taco();

        taco.chooseItemType();
        taco.chooseMeat();

        if (!taco.getItemType().equals("3 Taco Plate Special")) {
            taco.chooseShellType();
        }

        order.addTaco(taco);

        System.out.println("Added: " + taco);
    }

    public void addDrink() {

        Drink drink = new Drink();

        drink.chooseSize();
        drink.chooseType();

        order.addDrink(drink);

        System.out.println("Added: " + drink);
    }
    public void addChipsAndSalsa() {
        ChipsAndSalsa chips = new ChipsAndSalsa();
        chips.chooseSalsa();
        order.addChipsAndSalsa(chips);
        System.out.println("Added: " + chips.getReceiptLine());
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
