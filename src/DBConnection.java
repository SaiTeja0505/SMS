import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;
import java.util.logging.Logger;
import java.io.FileInputStream;

public class DBConnection {

    private static final Logger LOGGER = Logger.getLogger(DBConnection.class.getName());
    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/student_db";
    private static final String DEFAULT_USER = "root";
    private static final String DEFAULT_PASSWORD = "root";

    private static String URL = DEFAULT_URL;
    private static String USER = DEFAULT_USER;
    private static String PASSWORD = DEFAULT_PASSWORD;

    static {
        Properties props = new Properties();
        try (FileInputStream in = new FileInputStream("app.properties")) {
            props.load(in);
            URL = props.getProperty("db.url", DEFAULT_URL);
            USER = props.getProperty("db.user", DEFAULT_USER);
            PASSWORD = props.getProperty("db.password", DEFAULT_PASSWORD);
        } catch (Exception e) {
            LOGGER.info("app.properties not found or unreadable; using defaults");
        }
    }

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            LOGGER.severe("DB connection failed: " + e.getMessage());
            return null;
        }
    }
}
