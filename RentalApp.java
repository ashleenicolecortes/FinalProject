
import java.util.Scanner;

public class RentalApp {

    public static void main(String[] args) {
        Equipment[] inventory = {
            new Camera("E01", "Sony A7 IV Mirrorless", 1200.00),
            new Camera("E02", "Canon EOS R6 Mark II", 1350.00),
            new Camera("E03", "GoPro Hero 12 Action Cam", 550.00),
            new PowerTool("E04", "Bosch Rotary Hammer Drill", 450.00),
            new PowerTool("E05", "Makita Cordless Circular Saw", 380.00),
            new PowerTool("E06", "DeWalt Angle Grinder", 250.00)
        };

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMainMenu();
            int choice = readInt(scanner, "Enter your choice: ");

            switch (choice) {
                case 1:
                    viewEquipment(inventory);
                    break;
                case 2:
                    processRental(inventory, scanner);
                    break;
                case 3:
                    System.out.println("Thank you for using the Equipment Rental System. Goodbye!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid menu option. Please choose 1, 2, or 3.\n");
                    break;
            }
        }

        scanner.close();
    }

    private static void printMainMenu() {
        System.out.println("=== EQUIPMENT RENTAL SYSTEM ===");
        System.out.println("1. View equipment");
        System.out.println("2. Rent equipment");
        System.out.println("3. Exit");
    }

    private static void viewEquipment(Equipment[] inventory) {
        System.out.println();

        System.out.printf("%-5s %-8s %-32s %-12s %-10s%n",
                "#", "ID", "Equipment", "Daily Rate", "Status");

        System.out.println("--------------------------------------------------------------------------");

        for (int i = 0; i < inventory.length; i++) {
            Equipment item = inventory[i];

            String status = item.isAvailable() ? "Available" : "Rented";

            System.out.printf("%-5d %-8s %-32s %12.2f %-10s%n",
                    i + 1,
                    item.getEquipmentId(),
                    item.getName(),
                    item.getDailyRate(),
                    status);
        }

        System.out.println();
    }

    private static void processRental(Equipment[] inventory, Scanner scanner) {
        viewEquipment(inventory);

        int itemNumber = readInt(scanner, "Enter item number to rent: ");

        if (itemNumber < 1 || itemNumber > inventory.length) {
            System.out.println("Error: Invalid item number. No changes made.\n");
            return;
        }

        Equipment selected = inventory[itemNumber - 1];

        if (!selected.isAvailable()) {
            System.out.println("Error: '" + selected.getName()
                    + "' is already Rented. No changes made.\n");
            return;
        }

        int days = readInt(scanner, "Enter number of rental days: ");

        if (days < 1) {
            System.out.println("Error: Number of days must be at least 1. No changes made.\n");
            return;
        }

        double baseRental = selected.getDailyRate() * days;
        double totalFee = selected.calculateFee(days);
        double extraCharge = totalFee - baseRental;

        Rentable rentableItem = selected;
        rentableItem.rent(days);

        printRentalSummary(selected, days, baseRental, extraCharge, totalFee);
    }

    private static void printRentalSummary(Equipment item, int days,
            double baseRental, double extraCharge, double totalFee) {

        System.out.println("\n--- RENTAL SUMMARY ---");

        System.out.printf("Item         : %s%n", item.getName());
        System.out.printf("Equipment ID : %s%n", item.getEquipmentId());
        System.out.printf("Days         : %d%n", days);
        System.out.printf("Daily Rate   : %.2f%n", item.getDailyRate());
        System.out.printf("Base Rental  : %.2f%n", baseRental);
        System.out.printf("Extra Charge : %.2f%n", extraCharge);
        System.out.printf("Total Fee    : %.2f%n", totalFee);
        System.out.printf("New Status   : %s%n",
                item.isAvailable() ? "Available" : "Rented");

        System.out.println("----------------------\n");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input: please enter a whole number.");
            }
        }
    }
}
