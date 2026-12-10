public class PowerTool extends Equipment {
    private static final double DAILY_WEAR_CHARGE = 75.00;
    private boolean available = true;

    public PowerTool(String id, String name, double dailyRate) {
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
        return DAILY_WEAR_CHARGE * days;
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + getExtraCharge(days);
    }
}