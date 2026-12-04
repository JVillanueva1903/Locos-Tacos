import java.math.BigDecimal;
import java.util.Scanner;

public class Drink {
    public Drink() {
    }

    public void chooseSize() {
    }

    public void chooseType() {
    }

    public BigDecimal getPrice() {
        return null;
    }
}

class drink {

    private String size;
    private String type;
    private BigDecimal price;

    public drink() {
        size = "";
        type = "";
        price = BigDecimal.ZERO;
    }

    public void chooseSize() {

        Scanner input = new Scanner(System.in);

        System.out.println("\nChoose a drink size:");
        System.out.println("1. Small ($2.00)");
        System.out.println("2. Medium ($2.50)");
        System.out.println("3. Large ($3.00)");

        int choice = input.nextInt();

        switch (choice) {
            case 1:
                size = "Small";
                price = new BigDecimal("2.00");
                break;

            case 2:
                size = "Medium";
                price = new BigDecimal("2.50");
                break;

            case 3:
                size = "Large";
                price = new BigDecimal("3.00");
                break;

            default:
                System.out.println("Invalid choice. Small selected.");
                size = "Small";
                price = new BigDecimal("2.00");
        }
    }

    public void chooseType() {

        Scanner input = new Scanner(System.in);

        System.out.println("\nChoose a drink:");
        System.out.println("1. Cola");
        System.out.println("2. Water");
        System.out.println("3. Lemonade");

        int choice = input.nextInt();

        switch (choice) {
            case 1:
                type = "Cola";
                break;

            case 2:
                type = "Water";
                break;

            case 3:
                type = "Lemonade";
                break;

            default:
                System.out.println("Invalid choice. Water selected.");
                type = "Water";
        }
    }

    public String getSize() {
        return size;
    }

    public String getType() {
        return type;
    }

    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Drink [Size=" + size
                + ", Type=" + type
                + ", Price=$" + price + "]";
    }
}