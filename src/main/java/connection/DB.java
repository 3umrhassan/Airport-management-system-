package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DB {

    private static final String DEFAULT_URL =
            "jdbc:mysql://localhost:3306/airport?useSSL=true&serverTimezone=UTC";

    private static DB instance;
    private Connection connection;

    private DB() throws SQLException {
        String configuredUrl = System.getenv("AIRPORT_DB_URL");
        String url = configuredUrl == null || configuredUrl.isBlank() ? DEFAULT_URL : configuredUrl;
        String username = requireEnvironment("AIRPORT_DB_USERNAME");
        String password = requireEnvironment("AIRPORT_DB_PASSWORD");
        connection = DriverManager.getConnection(url, username, password);
    }

    public static synchronized Connection getConnection() {
        if (instance == null) {
            try {
                instance = new DB();
            } catch (SQLException e) {
                throw new IllegalStateException("Airport database is unavailable.", e);
            }
        }
        return instance.connection;
    }

    private static String requireEnvironment(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Required database setting is missing: " + name);
        }
        return value;
    }
}
