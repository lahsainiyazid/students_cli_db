package Main;
import model.Student;
import repository.StudentRepository;
import db.DbConnection;
public class Main {
    public static void main(String[] args) {

        System.out.println("Welcome to the jdbc system!");
        DbConnection.CreateTable();
        System.out.println("Table created!");
        DbConnection.InsertDb();
        System.out.println("Inserted rows into db!");
        System.out.println("Let's check rows from our db!");
        DbConnection.ReadDb();
    }
}