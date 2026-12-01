import java.math.BigDecimal;
import java.util.Scanner;

public class Topping {

    private String name;
    private BigDecimal price;

    public Topping() {
        name = "";
        price = BigDecimal.ZERO;
    }

    public Topping(String name, BigDecimal price) {
        this.name = name;
        this.price = price;
    }

    public void chooseTopping() {

        Scanner input = new Scanner(System.in);

        System.out.println("\nChoose a topping category:");
        System.out.println("1. Meat");
        System.out.println("2. Cheese");
        System.out.println("3. Sauce");
        System.out.println("4. Regular Toppings");

        int choice = input.nextInt();

        switch (choice) {
            case 1:
                name = "Meat";
                price = new BigDecimal("2.00");
                break;

            case 2:
                name = "Cheese";
                price = new BigDecimal("1.00");
                break;

            case 3:
                name = "Sauce";
                price = new BigDecimal("0.75");
                break;

            case 4:
                name = "Regular Toppings";
                price = new BigDecimal("1.25");
                break;

            default:
                System.out.println("Invalid choice.");
                name = "Regular Toppings";
                price = new BigDecimal("1.25");
        }
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return name + " ($" + price + ")";
    }
}