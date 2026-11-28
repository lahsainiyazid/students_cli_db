package repository;
import java.util.ArrayList;
import model.Student;
public class StudentRepository{
    static ArrayList<Student> students=new ArrayList<>();
    public void display_students(){
        for (int i=0;i<students.size();i++){
            students.get(i).display_student();
        }
    }
}