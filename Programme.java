import java.rmi.StubNotFoundException;
import java.util.ArrayList;

public class Programme{
    private String name;
    private String programmeCode;
    private ArrayList<Student> students;
    private ArrayList<Module> modules;
    private double passingQCA = 2.0;

    public Programme(String programmeCode, String name) {
        this.programmeCode = programmeCode;
        this.name = name;
        students = new ArrayList<Student>();
        modules = new ArrayList<Module>();
    }
    
    public Programme(String programmeCode, String name, double passingQCA) {
        this.programmeCode = programmeCode;
        this.name = name;
        students = new ArrayList<Student>();
        modules = new ArrayList<Module>();
        this.passingQCA = passingQCA;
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
    
    public double getPassingQCA(){
        return passingQCA;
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