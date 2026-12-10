
public class Camera extends Equipment {

    private static final double SECURITY_DEPOSIT = 500.00;

    public Camera(String id, String name, double dailyRate) {
        super(id, name, dailyRate);
    }

    public double getExtraCharge(int days) {
        return SECURITY_DEPOSIT;
    }

    @Override
    public double calculateFee(int days) {
        return (getDailyRate() * days) + getExtraCharge(days);
    }
}
