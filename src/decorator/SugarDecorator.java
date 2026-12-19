package decorator;

public class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + ", сахар";
    }

    @Override
    public double getCost() {
        return coffee.getCost() + 10.0;
    }
}