package bank.domain.strategies;

public class PercentageFeePolicy implements FeePolicy {
    private final double percentage;

    public PercentageFeePolicy(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double computeFee(double amount) {
        return amount * (this.percentage / 100.0);
    }
}