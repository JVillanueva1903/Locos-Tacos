import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;

public class order {

    private ArrayList<Taco> tacos;
    private ArrayList<Drink> drinks;
    private ArrayList<ChipsAndSalsa> chips;

    public order() {
        tacos = new ArrayList<>();
        drinks = new ArrayList<>();
        chips = new ArrayList<>();
    }

    public void addTaco(Taco taco) {
        tacos.add(taco);
    }

    public void addDrink(Drink drink) {
        drinks.add(drink);
    }

    public void addChipsAndSalsa(ChipsAndSalsa item) {
        chips.add(item);
    }

    public ArrayList<Taco> getTacos() {
        return tacos;
    }

    public ArrayList<Drink> getDrinks() {
        return drinks;
    }

    public ArrayList<ChipsAndSalsa> getChips() {
        return chips;
    }

    public BigDecimal getTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (Taco taco : tacos) {
            total = total.add(taco.getPrice());
        }

        for (Drink drink : drinks) {
            total = total.add(drink.getPrice());
        }

        for (ChipsAndSalsa c : chips) {
            total = total.add(c.getPrice());
        }

        return total;
    }
    public void saveReceipt() {
        System.out.println("Receipt saved.");
    }
}

public void saveReceipt() {

    try {

        File folder = new File("receipts");

        if (!folder.exists()) {
            folder.mkdir();
        }

        int orderNumber =
                folder.listFiles().length + 1;

        String fileName =
                "receipts/order" +
                        orderNumber +
                        ".txt";

        FileWriter writer =
                new FileWriter(fileName);

        writer.write("=== LOCOS TACOS RECEIPT ===\n\n");

        writer.write("TACOS\n");

        Taco[] tacos = new Taco[0];
        for (Taco taco : tacos) {
            writer.write(
                    taco.toString() + "\n"
            );
        }

        writer.write("\nDRINKS\n");

        Drink[] drinks = new Drink[0];
        for (Drink drink : drinks) {
            writer.write(
                    drink.toString() + "\n"
            );
        }

        writer.write("\nCHIPS & SALSA\n");

        ChipsAndSalsa[] chips = new ChipsAndSalsa[0];
        for (ChipsAndSalsa item : chips) {
            writer.write(
                    item.toString() + "\n"
            );
        }

        writer.write(
                "\nTOTAL: $" +
                        getTotal() +
                        "\n"
        );

        writer.close();

        System.out.println(
                "Receipt saved to " +
                        fileName
        );

    } catch (IOException e) {
        System.out.println(
                "Error saving receipt."
        );
    }
}

public String getTotal() {
    return total;
}

public void setTotal(String total) {
    this.total = total;
}

private String total;