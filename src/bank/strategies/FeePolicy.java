package bank.strategies;

public interface FeePolicy {
    double computeFee(double amount);
}