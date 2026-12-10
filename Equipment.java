
public abstract class Equipment implements Rentable {

    private String equipmentId;
    private String name;
    private double dailyRate;
    private String status;

    // Constructor
    public Equipment(String equipmentId, String name, double dailyRate) {
        this.equipmentId = equipmentId;
        this.name = name;
        this.dailyRate = dailyRate;
        this.status = "Available";
    }

    // Getters
    public String getEquipmentId() {
        return equipmentId;
    }

    public String getName() {
        return name;
    }

    public double getDailyRate() {
        return dailyRate;
    }

    public String getStatus() {
        return status;
    }

    // Check availability
    @Override
    public boolean isAvailable() {
        return status.equals("Available");
    }

    // Rent equipment
    @Override
    public void rent(int days) {
        if (days < 1) {
            System.out.println("Invalid rental days.");
        } else if (!isAvailable()) {
            System.out.println("This equipment is already rented.");
        } else {
            status = "Rented";
            System.out.println("Equipment successfully rented!");
        }
    }

    // Return equipment
    @Override
    public void returnItem() {
        status = "Available";
        System.out.println("Equipment successfully returned!");
    }

    // Abstract method
    public abstract double calculateFee(int days);
}
