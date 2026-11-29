package Main;
import model.Student;
import repository.StudentRepository;
import db.DbConnection;
public class Main {
    public static void main(String[] args) {

        System.out.println("Let's check rows from our db!");
        DbConnection.ReadDb();
    }
}