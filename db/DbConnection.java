package db;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DbConnection{
 public static Connection getConnection() throws SQLException{
     String url="jdbc:students.db";
     Connection conn=DriverManager.getConnection(url);
     return conn;
 }
}