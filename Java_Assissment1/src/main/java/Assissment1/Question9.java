package Assissment1;
import java.sql.*;
public class Question9 {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student1"; // DB name
        String user = "root";       // MySQL username
        String password = "Rash@25";   // MySQL password

        try {
            // Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to database
            Connection conn = DriverManager.getConnection(url, user, password);

            // Create Statement
            Statement stmt = conn.createStatement();

            // Execute query
            ResultSet rs = stmt.executeQuery("SELECT * FROM studentrecord");
// Process results
            System.out.println("ID\tName\tAge\tGrade");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int age = rs.getInt("age");
                String grade = rs.getString("grade");

                System.out.println(id + "\t" + name + "\t" + age + "\t" + grade);
            }

            // Close resources
            rs.close();
            stmt.close();
            conn.close();

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
