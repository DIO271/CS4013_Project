
public class Module {
    String code;
    String name;
    String professor;
    int semester;

    Module(String code, String name, String professor, int semester) {
        this.code = code;
        this.name = name;
        this.professor = professor;
        this.semester = semester;
    }

    public String toString() {
        return name;
    }
}