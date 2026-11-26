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

    public Student(String name, int id, int year,int semester, Programme programme) {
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

    public boolean identifyProgressionStatus(){
        return (calculateQCA(year, semester) >= programme.passingQCP);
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
        for(int i = 1; i <= (2*year - semester%2); i++){
            int year;
            int sem;
            if(semester%2==0){
                year = semester/2;
                sem = 2;
            }else{
                year = (semester+1)/2;
                sem = 1;
            }
            System.out.printf("+--------------------------------------------------------------------------------------------+---------------------------+\n");
            System.out.printf("| Year %d         Semester %d                                                                  |         Session    To-Date|\n", year, i);
            System.out.printf("|                                                                                            |                           |\n");
            System.out.printf("|Module       Title                                                        Grade   Credits   |QCA      %.2f       %.2f   |\n", calculateQCA(year, sem), calculateCumulativeQCA(year, sem));
            System.out.printf("|                                                                                            |                           |\n");
            for(ModuleResult m: grades){
                if(m.getModule().getYear() == year && m.getModule().getSemester()%2 == semester%2){
                    System.out.printf("|%-6s       %-50s             %s      %d       |                           |\n", m.getModule().getCode(), m.getModule().getName(), m.getGrade(), m.getModule().getCredits());
                }
            }            
            System.out.printf("+--------------------------------------------------------------------------------------------+---------------------------+\n\n");
        }
    }
    
    private double calculateCumulativeQCA(int year, int semester){
        double total = 0.00;
        int sem = 2*year - semester%2;
        if(year == 1){
            if(semester == 1){
                return calculateQCA(1,1);
            }else if(semester == 2){
                total += calculateQCA(1,1);
                total += calculateQCA(1,2);
                return total/2;
            }
        }else if(year == 2){
            if(semester == 1){
                return calculateQCA(2,1);
            }else if(semester == 2){
                total += calculateQCA(2,1);
                total += calculateQCA(2,2);
                return total/2;
            }
        }else if(year == 3){
            if(semester == 1){
                total += calculateQCA(2,1);
                total += calculateQCA(2,2);
                total += 2 * calculateQCA(3,1);
                return total/4;
            }else if(semester == 2){
                total += calculateQCA(2,1);
                total += calculateQCA(2,2);
                total += 2 * calculateQCA(3,1);
                total += 2 * calculateQCA(3,2);
                return total/6;
            }
        }else if(year == 4){
            if(semester == 1){
                total += calculateQCA(2,1);
                total += calculateQCA(2,2);
                total += 2 * calculateQCA(3,1);
                total += 2 * calculateQCA(3,2);
                total += 2 * calculateQCA(4,1);
                return total/8;
            }else if(semester == 2){
                total += calculateQCA(2,1);
                total += calculateQCA(2,2);
                total += 2 * calculateQCA(3,1);
                total += 2 * calculateQCA(3,2);
                total += 2 * calculateQCA(4,1);
                total += 2 * calculateQCA(4,2);
                return total/10;
            }
        }
        return 0;
    }
    
    private double calculateQCA(int year, int semester){
        double total = 0.00;
        int modules = 0;
        for(ModuleResult m: grades){
           if(m.getModule().getYear() == year && m.getModule().getSemester()%2 == semester%2){
               total += m.getQPV();
               modules++;
           } 
        }
        if(modules > 0){
            return total/modules;
        }else{
            return 0;
        }
    }
}