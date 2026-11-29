package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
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

    public static void CreateTable() {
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
            System.out.println("Query successfuly executed!");
        } catch (SQLException e) {
            System.out.println("Database error:" + e.getMessage());
        }

    }

    public static void read_csv() {
        try (BufferedReader reader = new BufferedReader(
                new FileReader("/home/yazid/java/db_students/data/students.csv"));) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("File Stream error!:" + e.getMessage());
        }
    }

    public static void ReadDb() {
        String query = """
                SELECT * FROM students;
                """;
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs=stmt.executeQuery(query);
        ) {
                while (rs.next()) {
                    int id = rs.getInt("student_id");
                    String name = rs.getString("name");
                    String last_name = rs.getString("last_name");
                    String city = rs.getString("city");
                    int age = rs.getInt("age");
                    double grade = rs.getDouble("grade");
                    System.out.print("id:" + id + "|" + "name" + name + "|" + "last_name:" + last_name + "|" + "city" + city + "|" + "age" + age + "|" + "grade" + grade);
                    System.out.println("");
                }}
        catch (SQLException e) {
            System.out.println("Database error:"+e);
        }

    }

    public static void InsertDb() {
        String query = "Insert into students (student_id,name,last_name,city,age,grade) values (?,?,?,?,?,?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             BufferedReader br = new BufferedReader(new FileReader("/home/yazid/java/db_students/data/students.csv"));) {
            String line;
            br.readLine();
            while ((line=br.readLine())!=null){
                String []fields=line.split(",");
                stmt.setInt(1,Integer.parseInt(fields[0]));
                stmt.setString(2,fields[1]);
                stmt.setString(3,fields[2]);
                stmt.setString(4,fields[3]);
                stmt.setInt(5,Integer.parseInt(fields[4]));
                stmt.setDouble(6,Double.parseDouble(fields[5]));
                stmt.executeUpdate();
            }
            System.out.println("Successful insert!");
        } catch (SQLException e) {
            System.out.println("Database error" + e.getMessage());
        }
        catch (IOException e){
            System.out.println("File Reader error"+e.getMessage());
        }
    }
}
