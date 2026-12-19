package proxy;

public class RealDatabase implements Database {
    @Override
    public void query(String sql) {
        System.out.println("Выполняю запрос: " + sql);
    }
}
