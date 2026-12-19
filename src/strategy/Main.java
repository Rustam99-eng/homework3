package strategy;

public class Main {
    public static void main(String[] args) {
        OnlineStore store = new OnlineStore(new CardPayment());
        store.checkout();

        store.setStrategy(new CashPayment());
        store.checkout();
    }
}
