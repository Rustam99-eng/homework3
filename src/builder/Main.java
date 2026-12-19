package builder;

public class Main {
    public static void main(String[] args) {
        Pizza.Builder builder = new Pizza.Builder();
        Pizza pizza = builder
                .addCheese("Моцарелла")
                .addSauce("Томатный")
                .setSize("Большая")
                .build();

        pizza.describe();
    }
}
