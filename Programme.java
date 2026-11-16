import java.rmi.StubNotFoundException;
import java.util.ArrayList;

public class Programme{
    Module[] modules;
    String name;
    String programmeCode;
    ArrayList<Student> students;
    double passingQCP = 2.0;

    public Programme(String programmeCode, String name) {
        this.programmeCode = programmeCode;
        this.name = name;
        students = new ArrayList<Student>();
    }

    public String getCode(){
        return "1234";
    }
    
    public String getName(){
        return name;
    }

    public void addModule(Module module){
        System.out.println("Adding module");
    }

    public void addStudent(Student student){
        System.out.println("Adding student");
    }

    public Student getStudent(String studentId){
        return students.get(0);
    }

    public String toString(){
        return name;
    }
}