
public class Module {
    String code;
    String name;
    String professor;
    int year;
    int semester;
    int credits;

    Module(String code, String name, int year, int semester, String professor, int credits) {
        this.code = code;
        this.name = name;
        this.year = year;
        this.semester = semester;
        this.professor = professor;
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
    
    public int getCredits(){
        return credits;
    }

    @Override 
    public Object clone() throws CloneNotSupportedException{
        return super.clone();
    }    

    @Override
    public String toString() {
        return name;
    }
}