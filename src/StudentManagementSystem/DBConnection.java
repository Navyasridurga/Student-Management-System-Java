
package StudentManagementSystem;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        String url = "jdbc:mysql://localhost:3306/student_db";
        String username = "root";
        String password = System.getenv("DB_PASSWORD");

        try {

            if (password == null || password.isEmpty()) {
                throw new IllegalStateException(
                    "DB_PASSWORD environment variable is not set!"
                );
            }

            con = DriverManager.getConnection(
                url,
                username,
                password
            );

            System.out.println("Database Connected Successfully!");

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();

        } catch (IllegalStateException e) {

            System.out.println(e.getMessage());

        }

        return con;
    }
}
