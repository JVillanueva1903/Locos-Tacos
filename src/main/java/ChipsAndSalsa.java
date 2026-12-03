import java.math.BigDecimal;
import java.util.Scanner;

public class ChipsAndSalsa {

    private String salsaType;
    private BigDecimal price;

    public ChipsAndSalsa() {
        salsaType = "";
        price = new BigDecimal("1.50");
    }

    public void chooseSalsa() {

        Scanner input = new Scanner(System.in);

        System.out.println("\nChoose a salsa:");
        System.out.println("1. Mild");
        System.out.println("2. Medium");
        System.out.println("3. Hot");

        int choice = input.nextInt();

        switch (choice) {
            case 1:
                salsaType = "Mild";
                break;
            case 2:
                salsaType = "Medium";
                break;
            case 3:
                salsaType = "Hot";
                break;
            default:
                System.out.println("Invalid choice. Mild selected.");
                salsaType = "Mild";
        }
    }

    public String getSalsaType() {
        return salsaType;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public String getReceiptLine() {
        return "Chips & Salsa (" + salsaType + ") - $" + price;
    }

    @Override
    public String toString() {
        return getReceiptLine();
    }
}