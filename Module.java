
public class Module {
    String code;
    String name;
    String professor;
    int year;
    int semester;
    int credits;

    Module(String code, String name, String professor, int semester) {
        this.code = code;
        this.name = name;
        this.professor = professor;
        this.year = year;
        this.semester = semester;
        this.credits = credits;
    }

    public String getCode() {
        return code;
    }
    
    public String getName() {
        return name;
    }
    
    public int getYear(){
        return year;
    }
    
    public int getSemester(){
        return semester;
    }
    
    @Override
    public String toString() {
        return name;
    }
}