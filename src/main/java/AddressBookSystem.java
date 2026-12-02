
package Mysql;

import java.sql.*;

public class AddressBookSystem {

    /*
     * This program demonstrates database operations using JDBC and MySQL.
     * It performs operations such as creating tables, inserting, updating,
     * deleting, retrieving records, and grouping data from an Address Book.
     */

    public static void main(String[] args) {

        // Database connection details
        String url = "jdbc:mysql://localhost:3306/AddressBookService";
        String username = "root";
        String pass = "";

        // SQL query to create the database if it does not exist
        // String query = "CREATE DATABASE IF NOT EXISTS AddressBookService";

        // SQL query to select the AddressBookService database
        // String query1 = "USE AddressBookService";

        // SQL query to create the AddressBooks table
        /*
        String query = "CREATE TABLE AddressBooks(" +
                "First varchar(20), " +
                "LastName varchar(20)," +
                "Address varchar(30)," +
                "City varchar(20)," +
                "State varchar(30)," +
                "ZipCode int," +
                "PhoneNumber int," +
                "Email varchar(20))";
        */

        // SQL query to insert multiple address book records
        /*
        String query = "INSERT INTO AddressBooks VALUES " +
                "(\"Pokuru\",\"Akhil Durgesh\",\"Kadapa, Andhra Pradesh\",\"Kadapa\",\"Andhra Pradesh\",603203,79933,\"akhil@gmail.com\")," +
                "(\"Kokatam\",\"charan\",\"Kadapa, Andhra Pradesh\",\"Kadapa\",\"Andhra Pradesh\",603203,70133,\"charan@gmail.com\")," +
                "(\"kantla\",\"Avinash\",\"Hyderbad, Telengana\",\"Hyderbad\",\"Telengana\",524232,32895,\"avinash@gmail.com\")";
        */

        // SQL query to update a customer's phone number
        // String query = "UPDATE AddressBooks SET PhoneNumber = 7893060 WHERE LastName = \"Akhil Durgesh\"";

        // SQL query to delete a record using the first name
        // String query = "DELETE FROM AddressBooks WHERE First = \"Kantla\"";

        // SQL query to retrieve records belonging to Andhra Pradesh
        // String query = "SELECT * FROM AddressBooks WHERE State = \"Andhra Pradesh\"";

        // SQL query to count the number of people in each state
        String query = "SELECT State, COUNT(First) FROM AddressBooks GROUP BY State";

        try {

            // Load and register the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection with the MySQL database
            Connection con = DriverManager.getConnection(url, username, pass);

            // Create a Statement object to execute SQL queries
            Statement st = con.createStatement();

            // Execute SELECT query and store the result in ResultSet
            ResultSet rs = st.executeQuery(query);

            // Iterate through each row returned by the query
            while (rs.next()) {

                // Retrieve and display the first name
                System.out.print(rs.getString("First"));
                System.out.print(" ");

                // Retrieve and display the last name
                System.out.print(rs.getString("LastName"));
                System.out.print(" ");

                // Retrieve and display the address
                System.out.print(rs.getString("Address"));
                System.out.print(" ");

                // Retrieve and display the city
                System.out.print(rs.getString("City"));
                System.out.print(" ");

                // Retrieve and display the state
                System.out.print(rs.getString("State"));
                System.out.print(" ");

                // Retrieve and display the ZIP code
                System.out.print(rs.getInt("ZipCode"));
                System.out.print(" ");

                // Retrieve and display the phone number
                System.out.print(rs.getInt("PhoneNumber"));
                System.out.print(" ");

                // Retrieve and display the email address
                System.out.print(rs.getString("Email"));

                System.out.println();
            }

            System.out.println();

            // Close database resources
            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {

            // Display the exception if a database operation fails
            throw new RuntimeException(e);
        }
    }
}
