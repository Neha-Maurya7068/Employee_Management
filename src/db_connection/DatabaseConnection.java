package db_connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/employee_management";

    private static final String USERNAME =
            "root";

    private static final String PASSWORD =
            "Neha8052@#$";

    public static Connection getConnection() {

        Connection con = null;

        try {

            Class.forName(
            "com.mysql.cj.jdbc.Driver"
            );

            con =
            DriverManager.getConnection(
                    URL,
                    USERNAME,
                    PASSWORD
            );

        } catch(Exception e) {

            e.printStackTrace();
        }

        return con;
    }
}