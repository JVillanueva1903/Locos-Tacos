import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        OrderScreen orderScreen = new OrderScreen();

        boolean running = true;

        while (running) {

            orderScreen.displayOrderScreen();

            System.out.print("\nChoice: ");
            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    orderScreen.addTaco();
                    break;

                case 2:
                    orderScreen.addDrink();
                    break;

                case 3:
                    orderScreen.addChipsAndSalsa();
                    break;

                case 4:
                    orderScreen.checkout();
                    running = false;
                    break;

                case 5:
                    orderScreen.cancelOrder();
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }

        input.close();
    }
}