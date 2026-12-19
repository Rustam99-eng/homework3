package decorator;

public class Main {
    public static void main(String[] args) {
        Coffee coffee = new SugarDecorator(new MilkDecorator(new Espresso()));
        System.out.println(coffee.getDescription() + " — " + coffee.getCost());
    }
}