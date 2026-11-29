package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class DbConnection {
    public static Connection getConnection() throws SQLException {
        String url = "jdbc:sqlite:students.db";
        Connection conn = DriverManager.getConnection(url);
        return conn;
    }

    public static void CreateTable() throws SQLException {
        String query = """
                CREATE TABLE IF NOT EXISTS students  (student_id integer primary key,
                name text not null,
                last_name text not null,
                city text not null,
                age integer not null  check (age>0),
                grade REAL not null check (grade between 0 and 20));
                """;
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();) {
            stmt.executeUpdate(query);
        }
        System.out.println("Query successfuly executed!");
    }

    public static void Insert() {
        try (BufferedReader reader = new BufferedReader(
                new FileReader("/home/yazid/java/db_students/data/students.csv"));) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("File Stream error!:" + e.getMessage());
        }

        System.out.println("Succesffuly read csv!");
    }
}