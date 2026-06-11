package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbConnection {

    public static Connection getConnection() throws Exception {

        Class.forName("org.postgresql.Driver");

        String url = "jdbc:postgresql://localhost:5432/teacher_management";
        String username = "postgres";
        String password = "shxtouorshottom";

        return DriverManager.getConnection(url, username, password);
    }
}