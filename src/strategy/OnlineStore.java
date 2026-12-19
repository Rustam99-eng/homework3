package strategy;

public class OnlineStore {
    private PaymentStrategy strategy;

    public OnlineStore(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void checkout() {
        strategy.pay();
    }
}
