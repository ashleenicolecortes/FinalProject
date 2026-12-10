
public class PowerTool extends Equipment {

    private static final double DAILY_WEAR_CHARGE = 75.00;

    public PowerTool(String id, String name, double dailyRate) {
        super(id, name, dailyRate);
    }

    public double getExtraCharge(int days) {
        return DAILY_WEAR_CHARGE * days;
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + getExtraCharge(days);
    }
}
