public class Module{
    String moduleCode;
    String name;
    String professor;
    Student[] students;
    int semester;

    public Module(String moduleCode, String name, String professor, int semester){
        this.moduleCode = moduleCode;
        this.name = name;
        this.professor = professor;
        this.semester = semester;
    }

    public Module(String line){
        System.out.println("No proper constructor");
    }

    public String toString(){
        return name;
    }
}