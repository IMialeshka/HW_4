package by.vadarod.homework.tools;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionToPg {
    private static final String login = "postgres";
    private static final String password = "19850515";
    private static final String url = "jdbc:postgresql://localhost:5432/postgres";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, login, password);
    }
}
