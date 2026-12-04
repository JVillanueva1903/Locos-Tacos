import java.math.BigDecimal;
import java.util.Scanner;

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

        Scanner input = new Scanner(System.in);

        String again;

        do {

            Topping topping = new Topping();

            System.out.println("Choose topping type:");
            System.out.println("1. Cheese");
            System.out.println("2. Sauce");
            System.out.println("3. Regular Topping");

            int choice = input.nextInt();

            switch (choice) {
                case 1:
                    topping.chooseCheese();
                    break;
                case 2:
                    topping.chooseSauce();
                    break;
                case 3:
                    topping.chooseRegularTopping();
                    break;
            }

            taco.addTopping(topping);

            System.out.print("Add another topping? (y/n): ");
            again = input.next();

        } while (again.equalsIgnoreCase("y"));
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

        System.out.println("\n=== LOCOS TACOS RECEIPT ===");

        System.out.println("Tacos:");
        for (Taco taco : order.getTacos()) {
            System.out.println(taco);
        }

        System.out.println("\nDrinks:");
        for (Drink drink : order.getDrinks()) {
            System.out.println(drink);
        }

        System.out.println("\nChips & Salsa:");
        for (ChipsAndSalsa chips : order.getChips()) {
            System.out.println(chips);
        }

        System.out.println("\nTotal: $" + order.getTotal());

        order.saveReceipt();

        System.out.println("\nThank you for choosing Locos Tacos!");
    }

    public void cancelOrder() {
        order = new Order();

        System.out.println("Order cancelled.");
    }
}
