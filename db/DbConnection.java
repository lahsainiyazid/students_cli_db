package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;
public class DbConnection{
 public static Connection getConnection() throws SQLException{
     String url="jdbc:sqlite:students.db";
     Connection conn=DriverManager.getConnection(url);
     return conn;
 }
    public static void CreateTable ()throws SQLException{
     String query= """
             CREATE TABLE IF NOT EXISTS students  (student_id integer primary key,
             name text not null,
             last_name text not null,
             city text not null,
             age integer not null  check (age>0),
             grade REAL not null check (grade between 0 and 20));
             """;
try (Connection conn=getConnection();
Statement stmt=conn.createStatement();){
  stmt.executeUpdate(query);
}
System.out.println("Query successfuly executed!");
    }
}