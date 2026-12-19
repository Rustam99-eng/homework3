package chain;

public class EngineerHandler extends SupportHandler {
    @Override
    public void handle(String request) {
        if ("technical".equals(request)) {
            System.out.println("Инженер обработал запрос: " + request);
        } else if (nextHandler != null) {
            nextHandler.handle(request);
        }
    }
}