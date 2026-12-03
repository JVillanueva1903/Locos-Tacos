import java.math.BigDecimal;
import java.util.Scanner;

public class Topping {

    private String name;
    private boolean extraMeat;
    private boolean extraCheese;
    private BigDecimal price;

    public Topping() {
        name = "";
        extraMeat = false;
        extraCheese = false;
        price = BigDecimal.ZERO;
    }

    public void chooseMeat() {

        Scanner input = new Scanner(System.in);

        System.out.println("\nChoose a meat:");
        System.out.println("1. Carne Asada");
        System.out.println("2. Pollo");
        System.out.println("3. Al Pastor");
        System.out.println("4. Carnitas");
        System.out.println("5. Chorizo");
        System.out.println("6. Pescado");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> name = "Carne Asada";
            case 2 -> name = "Pollo";
            case 3 -> name = "Al Pastor";
            case 4 -> name = "Carnitas";
            case 5 -> name = "Chorizo";
            case 6 -> name = "Pescado";
            default -> name = "Pollo";
        }

        System.out.print("Extra meat for $0.50? (y/n): ");
        String answer = input.next();

        if (answer.equalsIgnoreCase("y")) {
            extraMeat = true;
            price = price.add(new BigDecimal("0.50"));
        }
    }

    public void chooseCheese() {

        Scanner input = new Scanner(System.in);

        System.out.println("\nChoose cheese:");
        System.out.println("1. Cheddar");
        System.out.println("2. Monterey Jack");
        System.out.println("3. Queso Fresco");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> name = "Cheddar";
            case 2 -> name = "Monterey Jack";
            case 3 -> name = "Queso Fresco";
            default -> name = "Cheddar";
        }

        System.out.print("Extra cheese for $0.50? (y/n): ");
        String answer = input.next();

        if (answer.equalsIgnoreCase("y")) {
            extraCheese = true;
            price = price.add(new BigDecimal("0.50"));
        }
    }

    public void chooseSauce() {

        Scanner input = new Scanner(System.in);

        System.out.println("\nChoose a sauce:");
        System.out.println("1. Mild");
        System.out.println("2. Salsa Roja");
        System.out.println("3. Salsa Verde");
        System.out.println("4. Diablo");
        System.out.println("5. Habanero");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> name = "Mild";
            case 2 -> name = "Salsa Roja";
            case 3 -> name = "Salsa Verde";
            case 4 -> name = "Diablo";
            case 5 -> name = "Habanero";
            default -> name = "Mild";
        }
    }

    public void chooseRegularTopping() {

        Scanner input = new Scanner(System.in);

        System.out.println("\nChoose a topping:");
        System.out.println("1. Lettuce");
        System.out.println("2. Tomato");
        System.out.println("3. Onion");
        System.out.println("4. Cilantro");
        System.out.println("5. Pico de Gallo");
        System.out.println("6. Guacamole");
        System.out.println("7. Jalapenos");
        System.out.println("8. Corn");
        System.out.println("9. Lime Wedges");

        int choice = input.nextInt();

        switch (choice) {
            case 1 -> name = "Lettuce";
            case 2 -> name = "Tomato";
            case 3 -> name = "Onion";
            case 4 -> name = "Cilantro";
            case 5 -> name = "Pico de Gallo";
            case 6 -> name = "Guacamole";
            case 7 -> name = "Jalapenos";
            case 8 -> name = "Corn";
            case 9 -> name = "Lime Wedges";
            default -> name = "Lettuce";
        }
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getReceiptLine() {

        StringBuilder receipt = new StringBuilder(name);

        if (extraMeat) {
            receipt.append(" + Extra Meat ($0.50)");
        }

        if (extraCheese) {
            receipt.append(" + Extra Cheese ($0.50)");
        }

        return receipt.toString();
    }

    @Override
    public String toString() {
        return getReceiptLine();
    }
}