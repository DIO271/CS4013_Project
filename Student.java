import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
public class Student{
    private String name;
    private int id;
    private int year;
    private int semester;
    private Programme programme;
    private ArrayList<ModuleResult> grades;

    public Student(String name, int id, int year, Programme programme) {
        this.name = name;
        this.id = id;
        this.year = year;
        this.semester = semester;
        this.programme = programme;
        this.grades = new ArrayList<>();
    }
    
    public String getName(){
        return name;
    }
    
    public int getID(){
        return id;
    }
    
    public int getYear(){
        return year;
    }

    public Programme getProgramme(){
        return programme;
    }
    
    public void addResult(Module module, double score){
        grades.add(new ModuleResult(module, score));    
    }
    
    public void printTranscript(){
        LocalDate date = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MMM/yyyy");

        
        System.out.printf("+------------------------------------------------------------------------------------------------------------------------+\n");
        System.out.printf("|                                     University of Limerick                                                             |\n");
        System.out.printf("|                                                                                                                        |\n");
        System.out.printf("|%s                          Student Full Transcript                                       %8d             |\n", date.format(formatter), id);
        System.out.printf("|                                                                                                                        |\n");
        System.out.printf("+------------------------------------------------------------------------------------------------------------------------+\n");
        System.out.printf("Name: %s\n\n", name);
        System.out.printf("Course: %s - %s\n\n", programme.getCode(), programme.getName());
        for(int i = 1; i <= semester; i++){
            System.out.printf("+--------------------------------------------------------------------------------------------+---------------------------+\n");
            System.out.printf("| Year %d         Semester %d                                                                  |            Session To-Date|\n", year, i);
            System.out.printf("|                                                                                            |                           |\n");
            System.out.printf("|Module       Title                                                        Grade   Credits   |QCS         1.000          |\n");
            System.out.printf("|                                                                                            |QCA         30.00   30.00  |\n");
            for(ModuleResult m: grades){
                if(/*semster of module == current semester in loop */true){
                    System.out.printf("|%6s       %50s             %s      %d       |Cred Hours  30.00   30.00  |\n", m.getModule().getCode(), m.getModule().getName(), m.getGrade());
                }
            }            
            System.out.printf("+--------------------------------------------------------------------------------------------+---------------------------+\n\n");
        }
    }
    
    public double calculateQCA(){
        return 0;
    }
}