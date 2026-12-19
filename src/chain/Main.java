package chain;

public class Main {
    public static void main(String[] args) {
        SupportHandler operator = new OperatorHandler();
        SupportHandler engineer = new EngineerHandler();
        SupportHandler director = new DirectorHandler();

        operator.setNext(engineer).setNext(director);

        operator.handle("simple");
        operator.handle("technical");
        operator.handle("critical");
        operator.handle("unknown");
    }
}