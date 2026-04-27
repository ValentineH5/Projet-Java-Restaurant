package fr.epf.restaurant.persistence;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.stream.Collectors;
import org.h2.jdbcx.JdbcDataSource;

public class ConnectionManager {
    private static final String DB_CONNECTION = "jdbc:h2:~/RestaurantEPF";
    private static final String DB_USER = "";
    private static final String DB_PASSWORD = "";
    private static JdbcDataSource datasource = null;

    private static void init() {
        if (datasource == null) {
            datasource = new JdbcDataSource();
            datasource.setURL(DB_CONNECTION);
            datasource.setUser(DB_USER);
            datasource.setPassword(DB_PASSWORD);
            initSchema();
        }
    }

    private static void initSchema() {
        try (InputStream is = ConnectionManager.class.getClassLoader().getResourceAsStream("schema.sql")) {
            if (is == null) {
                return;
            }
            String sql = new BufferedReader(new InputStreamReader(is))
                    .lines().collect(Collectors.joining("\n"));
            try (Connection connection = datasource.getConnection();
                 Statement statement = connection.createStatement()) {
                for (String query : sql.split(";")) {
                    String trimmed = query.trim();
                    if (!trimmed.isEmpty()) {
                        statement.execute(trimmed);
                    }
                }
            }
        } catch (IOException | SQLException e) {
            throw new RuntimeException("Erreur lors de l'initialisation du schéma", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        init();
        return datasource.getConnection();
    }
}
