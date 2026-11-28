package repository;
import java.util.ArrayList;
import java.util.Scanner;
import model.Student;
public class StudentRepository{
    static ArrayList<Student> students=new ArrayList<>();
    static Scanner sc=new Scanner(System.in);
    public void display_students(){
        for (int i=0;i<students.size();i++){
            students.get(i).display_student();
        }
    }
    public static void  create_student(){
        System.out.println("Enter Name:");
        String name=sc.nextLine();
        System.out.println("Enter last name:");
        String last_name=sc.nextLine();
        System.out.println("Enter city:");
        String city=sc.nextLine();
        System.out.println("Enter age:");
        int age=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Grade!");
        double grade=sc.nextDouble();
        sc.nextLine();
        Student s=new Student(name,last_name,city,age,grade);
        students.add(s);
    }
}