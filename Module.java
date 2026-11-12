import java.util.ArrayList;

public class Module {
    String code;
    String name;
    String professor;
    ArrayList<Student> students;
    int semester;

    Module(String code, String name, String professor, int semester) {
        this.code = code;
        this.name = name;
        this.professor = professor;
        this.semester = semester;
    }

    public Module(String line) {
        System.out.println("No proper constructor");
    }

    public String toString() {
        return name;
    }
}