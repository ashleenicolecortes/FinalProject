public class Camera extends Equipment {
    private static final double SECURITY_DEPOSIT = 500.00;
    private boolean available = true;

    public Camera(String id, String name, double dailyRate) {
        super(id, name, dailyRate);
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public void rent(int days) {
        if (!available || days < 1) {
            return;
        }
        available = false;
    }

    @Override
    public void returnItem() {
        available = true;
    }

    public double getExtraCharge(int days) {
        return SECURITY_DEPOSIT;
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + getExtraCharge(days);
    }
}