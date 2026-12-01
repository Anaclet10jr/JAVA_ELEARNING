
package sms.database;

import java.sql.Connection;

public class TestConnection {

    public static void main(String[] args) {

        Connection connection =
            DatabaseConnection.getConnection();

        if (connection != null) {

            System.out.println(
                "Database connected successfully!"
            );

            try {
                connection.close();

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } else {

            System.out.println(
                "Unable to connect to database!"
            );
        }
    }
}
