package proxy;

public class ProxyDatabase implements Database {
    private final RealDatabase realDatabase = new RealDatabase();

    @Override
    public void query(String sql) {
        System.out.println("Проверка прав доступа...");
        realDatabase.query(sql);
    }
}
