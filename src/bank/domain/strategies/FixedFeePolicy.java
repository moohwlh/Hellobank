package bank.domain.strategies;

public class FixedFeePolicy implements FeePolicy {
    private final double fee;

    public FixedFeePolicy(double fee) {
        this.fee = fee;
    }

    @Override
    public double computeFee(double amount) {
        return this.fee;
    }
}