package model;
public class Student{
    static int global_id;
    private int id;
    private String name;
    private String last_name;
    private String city;
    private int age;
    private double grade;
    public Student(String name,String last_name,String city,int age,double grade){
        this.name=name;
        this.last_name=last_name;
        this.city=city;
        this.age=age;
        this.grade=grade;
        global_id++;
    }
    public static int get_global_id(){
        return global_id;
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
