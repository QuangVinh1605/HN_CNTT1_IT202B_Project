package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/phone_store_db";
    private static final String USER = "root";
    private static final String PASS = "123456789";

    public static Connection getConnection() throws SQLException  {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
