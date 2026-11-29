package Main;
import java.util.Scanner;
import model.Student;
import repository.StudentRepository;
import db.DbConnection;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Welcome to your cli student management system:");
        int choice=-1;
        while (choice!=100){
            System.out.println("Menu:");
            System.out.println("1->Show db");
            System.out.println("2->Show student");
            System.out.println("3->Update Name:");
            System.out.println("4->Update Last Name:");
            System.out.println("5->Update City:");
            System.out.println("6->Update Age:");
            System.out.println("7->Update Grade:");
            System.out.println("8->Insert Student");
            System.out.println("9->Delete Student:");
            System.out.println("100->Quit!");
            System.out.println("Enter your choice!");
            choice=Integer.parseInt(sc.nextLine());
            switch (choice){
                case 1:
                    DbConnection.ReadDb();
                    break;
                case 2:
                    DbConnection.ReadStudent();
                    break;
                case 3:
                    DbConnection.UpdateName();
                    break;
                case 4:
                    DbConnection.UpdateLastName();
                    break;
                case 5:
                    DbConnection.UpdateCity();
                case 6:
                    DbConnection.UpdateAge();
                    break;
                case 7:
                    DbConnection.UpdateGrade();
                case 8:
                    DbConnection.InsertStudent();
                case 9:
                    DbConnection.DeleteStudent();
                case 100:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Enter a valid number!");
            }
        }
    }
}