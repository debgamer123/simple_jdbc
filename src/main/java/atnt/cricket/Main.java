package atnt.cricket;

import org.postgresql.Driver;

import java.sql.*;

public class Main {
    public static void main(String[] args) {
        ResultSet rs = null;
        //load postgresql driver
        try {
            Class.forName("org.postgresql.Driver");
            System.out.println("PostgreSQL JDBC driver loaded successfully");
            //create connection
            Connection connection = DriverManager.getConnection("jdbc:postgresql://localhost:5432/demo", "debayana", "AT&TDeveloper#123");
            System.out.println("Connected to the PostgreSQL server successfully");
            //create statement
            Statement statement = connection.createStatement();
            String sql = "SELECT * FROM public.students ORDER BY studentid ASC";
            //execute query
            rs = statement.executeQuery(sql);
            //process result
            while (rs.next()){
                System.out.println("Student Name: " + rs.getString("studentname") );
            }
            //close resources
            connection.close();
        } catch (ClassNotFoundException e) {
            System.err.println("Failed to load PostgreSQL JDBC driver");
            e.printStackTrace();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}