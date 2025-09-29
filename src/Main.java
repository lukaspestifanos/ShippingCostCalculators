import java.util.Scanner;

public class ShipCostCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask the user for item price
        System.out.print("Enter the price of the item: ");
        double price = scanner.nextDouble();

        // Determine shipping cost
        double shipping;
        if (price >= 100) {
            shipping = 0;
        } else {
            shipping = price * 0.02;
        }

        // Calculate total
        double total = price + shipping;

        // Output results
        System.out.printf("Shipping cost: $%.2f%n", shipping);
        System.out.printf("Total price: $%.2f%n", total);

        scanner.close();
    }
}
