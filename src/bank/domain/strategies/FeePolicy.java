package bank.domain.strategies;

public interface FeePolicy {
    double computeFee(double amount);
}