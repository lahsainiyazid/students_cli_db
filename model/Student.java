package model;
import java.util.Scanner;
public class Student{
    static int global_id;
    static  Scanner sc=new Scanner(System.in);
    private int id;
    private String name;
    private String last_name;
    private String city;
    private int age;
    private double grade;
    public Student(String name,String last_name,String city,int age,double grade){
        this.id=global_id;
        this.name=name;
        this.last_name=last_name;
        this.city=city;
        this.age=age;
        this.grade=grade;
        global_id++;
    }
    //Function setters:
   public  void set_name(String name){
        this.name=name;
    }
    public void set_last_name(String last_name){
        this.last_name=last_name;
    }
   public void  set_city(String city){
        this.city=city;
    }
public void  set_age(int age){
        this.age=age;
 }
 public void set_grade(double grade){
        this.grade=grade;
 }
 //Function getters:
  public String  get_name(){
        return this.name;
  }
  public String get_last_name(){
        return this.last_name;
  }
  public String get_city(){
        return this.city;
  }
  public int get_age(){
        return this.age;
    }
    public double get_grade(){
        return this.grade;
    }
    public static Student create_student(){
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
        return s;
    }
  public void display_student(){
        System.out.println("ID:"+this.id);
        System.out.println("Name:"+this.name);
        System.out.println("Last_Name:"+this.last_name);
        System.out.println("City:"+this.city);
        System.out.println("Age:"+this.age);
        System.out.println("Grade"+this.grade);
  }
  public static void main(String[] args){
        System.out.println("Working on Student cli!");
  }
}
