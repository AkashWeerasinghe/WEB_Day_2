package lk.jiat;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Simple JDBC utility: creates connections on demand.
 * Use try-with-resources in callers to ensure cleanup.
 */
public final class DBUtil {

    // For real apps, move these to environment variables or a properties file.
    private static final String URL = "jdbc:mysql://localhost:3306/campus_db?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "Akash1234!";

    private DBUtil() { }

    // Optional: verify driver presence (JDBC 4 auto-loads it)
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ignore) {
            // Driver auto-registration should still work if on classpath
        }
    }

    /**
     * Returns a new connection each call.
     * Caller must close it (prefer try-with-resources).
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    /**
     * Helper to prepare a statement.
     */
    public static PreparedStatement prepare(Connection conn, String sql) throws SQLException {
        return conn.prepareStatement(sql);
    }

    /**
     * Convenience method to run INSERT/UPDATE/DELETE with parameters.
     */
    public static int executeUpdate(String sql, SqlSetter setter) throws SQLException {
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (setter != null) setter.apply(ps);
            return ps.executeUpdate();
        }
    }

    @FunctionalInterface
    public interface SqlSetter {
        void apply(PreparedStatement ps) throws SQLException;
    }
}
