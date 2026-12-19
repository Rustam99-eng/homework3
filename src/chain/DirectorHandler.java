package chain;

public class DirectorHandler extends SupportHandler {
    @Override
    public void handle(String request) {
        if ("critical".equals(request)) {
            System.out.println("Директор обработал запрос: " + request);
        } else if (nextHandler != null) {
            nextHandler.handle(request);
        } else {
            System.out.println("Запрос не обработан: " + request);
        }
    }
}