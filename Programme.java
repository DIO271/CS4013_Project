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
        return programmeCode;
    }
    
    public String getName(){
        return name;
    }

    public void addModule(Module module){
        System.out.println("Adding module");
    }

    public void addStudent(Student student){
        students.add(student);
    }

    public Student getStudent(int studentId){
        for (Student student : students) {
            if(student.getID() == studentId){
                return student;
            }
        }
        return new Student("Null", 0, 0, 0, null);
    }

    public String toString(){
        return name;
    }
}