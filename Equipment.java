
public abstract class Equipment implements Rentable {

    private String equipmentId;
    private String name;
    private double dailyRate;
    private String status;

    public Equipment(String equipmentId, String name, double dailyRate) {
        this.equipmentId = equipmentId;
        this.name = name;
        this.dailyRate = dailyRate;
        this.status = "Available";
    }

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

    @Override
    public boolean isAvailable() {
        return status.equals("Available");
    }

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

    @Override
    public void returnItem() {
        status = "Available";
        System.out.println("Equipment successfully returned!");
    }

    public abstract double calculateFee(int days);
}
