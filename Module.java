public class Module{
    String moduleCode;
    String name;
    String professor;
    Student[] students;
    int semester;

    Module(String moduleCode, String name, String professor, int semester){
        this.moduleCode = moduleCode;
        this.name = name;
        this.professor = professor;
        this.semester = semester;
    }
}