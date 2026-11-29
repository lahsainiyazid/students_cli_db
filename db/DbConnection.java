package db;
import java.util.Scanner;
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
    static Scanner sc=new Scanner(System.in);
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
    public static void ReadStudent(){
        String query= """
                Select * from students where 
                student_id=?;
                """;
        try(Connection conn=getConnection();
        PreparedStatement stmt=conn.prepareStatement(query);){
            System.out.println("Enter the id of the student you want to look up");
            int search_id=Integer.parseInt(sc.nextLine());
            stmt.setInt(1,search_id);
            ResultSet rs=stmt.executeQuery();
            if (rs.next()){
                int id=rs.getInt("student_id");
                String name=rs.getString("last_name");
                String last_name=rs.getString("name");
                String city=rs.getString("city");
                int age=rs.getInt("age");
                double grade=rs.getDouble("grade");
                System.out.println("id:"+id+"|name:"+name+"|last_name"+last_name+"|city:"+city+"|age:"+age+"|grade"+grade);
                System.out.println("Student retrieval successful!");
        }
            else{
                System.out.println("Student is unavailable!");
            }}
        catch (SQLException e){
            System.out.println("Database error"+e.getMessage());
        }
    }

    public static void InsertDb() {
        String query = "Insert into students (name,last_name,city,age,grade) values (?,?,?,?,?)";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             BufferedReader br = new BufferedReader(new FileReader("/home/yazid/java/db_students/data/students.csv"));) {
            String line;
            br.readLine();
            while ((line=br.readLine())!=null){
                String []fields=line.split(",");
              stmt.setString(1,fields[0]);
              stmt.setString(2,fields[1]);
              stmt.setString(3,fields[2]);
              stmt.setInt(4,Integer.parseInt(fields[3]));
              stmt.setDouble(5,Double.parseDouble(fields[4]));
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
    public static void InsertStudent(){
        String query="Insert into students (name,last_name,city,age,grade) values (?,?,?,?,?)";
        try (Connection conn=getConnection();
        PreparedStatement stmt=conn.prepareStatement(query)){
            System.out.println("Enter the  name of the student!;");
            String name=sc.nextLine();
            System.out.println("Enter the Last Name of the student:");
            String last_name=sc.nextLine();
            System.out.println("Enter the city of the student:");
            String city=sc.nextLine();
            System.out.println("Enter the age of the student:");
            int age=Integer.parseInt(sc.nextLine());
            System.out.println("Enter the grade of the student:");
            double grade=Double.parseDouble(sc.nextLine());
            stmt.setString(1,name);
            stmt.setString(2,last_name);
            stmt.setString(3,city);
            stmt.setInt(4,age);
            stmt.setDouble(5,grade);
            int rows=stmt.executeUpdate();
            if (rows==0){
                System.out.println("No student was inserted!");
            }
            if (rows==1) {
                System.out.println("Student successfuly inserted!");
            }
        }
        catch (SQLException e){
            System.out.println("Database Error"+e.getMessage());
        }
    }
    public static void UpdateName(){
        System.out.println("Enter the id of the student for which you want to update the name");
        int id=Integer.parseInt(sc.nextLine());
        System.out.println("Enter the new student name");
        String name=sc.nextLine();
        String query="""
              UPDATE students 
              set name=?
              where student_id=?
              """;
        try (Connection conn=getConnection();
        PreparedStatement stmt=conn.prepareStatement(query);){
            stmt.setString(1,name);
            stmt.setInt(2,id);
            int rows=stmt.executeUpdate();
            if (rows==0){
                System.out.println("No rows affected!");
            }
            if (rows==1){
                System.out.println("Student successfuly updated!");
            }
        }
        catch (SQLException e){
            System.out.println("Database error"+e);
        }
    }
public static void UpdateLastName() {
    String query= """
                update students set 
                last_name=?
                where student_id=?
                """;
    try (Connection conn=getConnection();
    PreparedStatement stmt=conn.prepareStatement(query)) {
        System.out.println("Enter the id of the student for which  you want to update the last_name!");
        int id=Integer.parseInt(sc.nextLine());
        System.out.println("Enter the new last_name:");
        String new_last_name=sc.nextLine();
        stmt.setString(1,new_last_name);
        stmt.setInt(2,id);
        int rows=stmt.executeUpdate();
        if (rows == 0) {
            System.out.println("No rows affected!");
        }
        if (rows==1){
            System.out.println("Update successfuly executed!");
            System.out.println("Student updated:"+id);
            System.out.println("New LastName:"+new_last_name);
        }
    } catch (SQLException e) {
        System.out.println("Database error" + e.getMessage());
    }
}
public static void UpdateCity(){
        String query= """
                update students 
                set city=?
                where student_id=?
                """;
        try (Connection conn=getConnection();
        PreparedStatement stmt=conn.prepareStatement(query);){
            System.out.println("Enter the id of the student for which you want to update the city:");
            int id=Integer.parseInt(sc.nextLine());
            System.out.println("Enter the new_city of the student:");
            String new_city=sc.nextLine();
            stmt.setString(1,new_city);
            stmt.setInt(2,id);
            int rows=stmt.executeUpdate();
            if (rows==0){
                System.out.println("No rows were updated!");
            }
            if (rows==1){
                System.out.println("Student city successfuly updated");
                System.out.println("Student updated:"+id);
                System.out.println("New city:"+new_city);
            }
        }
        catch(SQLException e){
            System.out.println("Database error"+e.getMessage());
        }
}
public static void UpdateAge(){
        String query= """
                UPDATE STUDENTS 
                SET age=?
                WHERE student_id=?
                """;
        try (Connection conn=getConnection();
        PreparedStatement stmt=conn.prepareStatement(query)){
            System.out.println("Enter the id of the student for which you want to update the age!");
            int id=Integer.parseInt(sc.nextLine());
            System.out.println("Enter the new age of the student:");
            int age=Integer.parseInt(sc.nextLine());
            stmt.setInt(1,age);
            stmt.setInt(2,id);
            int rows=stmt.executeUpdate();
            if (rows==0){
                System.out.println("No rows were affected!");
            }
            if (rows==1){
                System.out.println("Student age successfuly updated!");
                System.out.println("Student id:"+id);
                System.out.println("Student new age:"+age);           }
        }
        catch (SQLException e){
            System.out.println("Database error: "+e.getMessage());
        }
}
public static void UpdateGrade(){
        String query= """
                UPDATE students 
                set grade=?
                where student_id=?;
                """;
        try(Connection conn=getConnection();
        PreparedStatement stmt =conn.prepareStatement(query);){
            System.out.println("Enter the id of student for which you want to update the grade!");
            int id=Integer.parseInt(sc.nextLine());
            System.out.println("Enter the new grade of the student");
            double grade=Double.parseDouble(sc.nextLine());
            stmt.setDouble(1,grade);
            stmt.setInt(2,id);
            int rows=stmt.executeUpdate();
            if (rows==0){
                System.out.println("No rows were affected!");
            }
            if (rows==1){
                System.out.println("Student grade successfuly updated!");
                System.out.println("Student updated"+id);
                System.out.println("New Student grade"+grade);
            }
    }
        catch (SQLException e){
            System.out.println("Database error"+e.getMessage());
    }
}
public static void DeleteStudent(){
        String query= """
                DELETE  from students 
                where student_id=?;
                """;
        try (Connection conn=getConnection();
        PreparedStatement stmt=conn.prepareStatement(query)){
            System.out.println("Enter the id of the student you want to delete:");
            int id=Integer.parseInt(sc.nextLine());
            stmt.setInt(1,id);
            int rows=stmt.executeUpdate();
            if (rows==0){
                System.out.println("No student was deleted!");}
            if (rows==1){
                System.out.println("Student with id"+" "+id+" "+"was deleted!");
            }
        }
        catch (SQLException e){
            System.out.println("Database error"+e.getMessage());
        }
}
}
