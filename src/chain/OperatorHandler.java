package chain;

public class OperatorHandler extends SupportHandler {
    @Override
    public void handle(String request) {
        if ("simple".equals(request)) {
            System.out.println("Оператор обработал запрос: " + request);
        } else if (nextHandler != null) {
            nextHandler.handle(request);
        }
    }
}