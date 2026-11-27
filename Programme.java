import java.rmi.StubNotFoundException;
import java.util.ArrayList;

public class Programme{
    String name;
    String programmeCode;
    ArrayList<Student> students;
    ArrayList<Module> modules;
    double passingQCP = 2.0;

    public Programme(String programmeCode, String name) {
        this.programmeCode = programmeCode;
        this.name = name;
        students = new ArrayList<Student>();
        modules = new ArrayList<Module>();
    }

    public String getCode(){
        return programmeCode;
    }
    
    public String getName(){
        return name;
    }

    public void addModule(Module module){
        modules.add(module);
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

    @Override
    public String toString(){
        return name;
    }
}