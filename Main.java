package Main;
import model.Student;
import repository.StudentRepository;
import db.DbConnection;
public class Main {
    public static void main(String[] args) {

        System.out.println("Let's Update a student name  from our db!");
        DbConnection.UpdateStudentName();
        DbConnection.UpdateLastName();
        DbConnection.UpdateCity();
        DbConnection.ReadDb();
    }
}