import java.util.ArrayList;

public class Programme{
    Module[] modules;
    String name;
    String programmeCode;
    ArrayList<Student> students;

    public Programme(String programmeCode, String name) {
        this.programmeCode = programmeCode;
        this.name = name;
        students = new ArrayList<Student>();
    }

    public String getCode(){
        return "1234";
    }

    public void addModule(Module module){
        System.out.println("Adding module");
    }

    public void addStudent(Student student){
        System.out.println("Adding student");
    }

    public String toString(){
        return name;
    }
}