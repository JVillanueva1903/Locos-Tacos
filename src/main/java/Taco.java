import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Scanner;

public class Taco {

    private String itemType;
    private String shellType;
    private String meat;
    private BigDecimal price;
    private boolean specialDeal;
    private ArrayList<Topping> toppings;

    public Taco() {
        itemType = "";
        shellType = "";
        meat = "";
        price = BigDecimal.ZERO;
        specialDeal = false;
        toppings = new ArrayList<>();
    }

    public void chooseItemType() {

        Scanner input = new Scanner(System.in);

        System.out.println("\nChoose an item:");
        System.out.println("1. Single Taco ($3.50)");
        System.out.println("2. Taco Combo ($9.00)");
        System.out.println("3. Burrito ($8.50)");
        System.out.println("4. 3 Taco Plate Special ($9.99)");

        int choice = input.nextInt();

        switch (choice) {

            case 1:
                itemType = "Single Taco";
                price = new BigDecimal("3.50");
                specialDeal = false;
                break;

            case 2:
                itemType = "Taco Combo";
                price = new BigDecimal("9.00");
                specialDeal = false;
                break;

            case 3:
                itemType = "Burrito";
                price = new BigDecimal("8.50");
                specialDeal = false;
                break;

            case 4:
                itemType = "3 Taco Plate Special";
                shellType = "Hard Shell";
                price = new BigDecimal("9.99");
                specialDeal = true;
                break;

            default:
                itemType = "Single Taco";
                price = new BigDecimal("3.50");
        }
    }

    public void chooseShellType() {

        if (specialDeal) {
            System.out.println(
                    "3 Taco Plate uses Hard Shell tacos."
            );
            return;
        }

        Scanner input = new Scanner(System.in);

        System.out.println("\nChoose a shell:");
        System.out.println("1. Corn");
        System.out.println("2. Flour");
        System.out.println("3. Hard Shell");
        System.out.println("4. Bowl");

        int choice = input.nextInt();

        switch (choice) {
            case 1:
                shellType = "Corn";
                break;
            case 2:
                shellType = "Flour";
                break;
            case 3:
                shellType = "Hard Shell";
                break;
            case 4:
                shellType = "Bowl";
                break;
            default:
                shellType = "Flour";
        }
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
            case 1:
                meat = "Carne Asada";
                break;
            case 2:
                meat = "Pollo";
                break;
            case 3:
                meat = "Al Pastor";
                break;
            case 4:
                meat = "Carnitas";
                break;
            case 5:
                meat = "Chorizo";
                break;
            case 6:
                meat = "Pescado";
                break;
            default:
                meat = "Pollo";
        }
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getItemType() {
        return itemType;
    }

    public String getShellType() {
        return shellType;
    }

    public String getMeat() {
        return meat;
    }
    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public ArrayList<Topping> getToppings() {
        return toppings;
    }
    @Override
    public String toString() {

        String result;

        if (specialDeal) {

            result = itemType
                    + " | Meat: " + meat
                    + " | Includes: 3 Hard Shell Tacos, Jalapenos, Cheese";

        } else {

            result = itemType
                    + " | Shell: " + shellType
                    + " | Meat: " + meat;
        }

        if (toppings != null) {

            for (Topping topping : toppings) {
                result += "\n    - " + topping;
            }
        }

        result += " | $" + price;

        return result;
}}
