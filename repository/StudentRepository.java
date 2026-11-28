package repository;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Map;
import model.Student;
public class StudentRepository{
    static HashMap<Integer,Student> students=new HashMap<>();
    static Scanner sc=new Scanner(System.in);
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
        int global_id=s.get_global_id();
        students.put(global_id,s);
    }
    public void delete_student(){
        int global_id=Student.get_global_id();
        System.out.println("Enter the id of the student to delete!");
        int id=sc.nextInt();
        sc.nextLine();
        if (id<0||id>=global_id){
            throw new IllegalArgumentException("Invalid id!");
        }
        students.remove(id);
        System.out.println("Student successfully removed!");
       return ;
    }
    public void update_student(){
        int global_id=Student.get_global_id();
        System.out.println("Enter the id of the student you want to update");
        int id=sc.nextInt();
        sc.nextLine();
        if (id<0||id>=global_id){
            throw new IllegalArgumentException("Invalid id!");
        }
        System.out.println("Enter the name of the student:");
        String name=sc.nextLine();
        System.out.println("Enter the last name of the student:");
        String last_name=sc.nextLine();
        System.out.println("Enter the City of the student:");
        String city=sc.nextLine();
        System.out.println("Enter the age of the student:");
        int age=sc.nextInt();
        sc.nextLine();
        if (age<=0||age>=100){
            throw new IllegalArgumentException("Invalid age!");
        }
        System.out.println("Enter the grade of the student:");
        double grade=sc.nextDouble();
        sc.nextLine();
        if (grade<0||grade>20){
            throw new IllegalArgumentException("Invalid grade!");
        }
        Student s=new Student(name,last_name,city,age,grade);
        students.put(id,s);
        return ;
    }
    public static void display_students(){
        if (students.isEmpty()){
            System.out.println("No students currently registered!");
            return ;
        }
        for (Map.Entry<Integer,Student> set:students.entrySet()){
            int id=set.getKey();
            Student s=set.getValue();
            System.out.println("Student id:"+id);
            System.out.println("Name:"+s.get_name());
            System.out.println("Last_Name"+s.get_last_name());
            System.out.println("City:"+s.get_city());
            System.out.println("Age"+s.get_age());
            System.out.println("Grade:"+s.get_grade());
        }
    return ;}
}