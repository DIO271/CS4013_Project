import java.util.HashMap;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
/**
 * Class which represents a Student Transcript
 * 
 * @Author Conor Heffernan (25442872)
 * @version 14/11/2026
 */
public class Transcript{
    HashMap<Module, Double> grades;
    //private ArrayList<Module> Modules = new ArrayList<>();
    //private ArrayList<String>  = new ArrayList<>();

    public Transcript() {
        grades = new HashMap<Module, Double>();
    }

    public double getQCP(){
        return 4.0;
    }
    
    public static void printTranscript(){
        LocalDate date = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MMM/yyyy");
        int studentID = 25442872;
        String name = "Conor Heffernan";
        String course = "LM124 - Common Entry Mathematics";
        int semester = 2;
        
        System.out.printf("+------------------------------------------------------------------------------------------------------------------------+\n");
        System.out.printf("|                                     University of Limerick                                                             |\n");
        System.out.printf("|                                                                                                                        |\n");
        System.out.printf("|%s                          Student Full Transcript                                       %8d             |\n", date.format(formatter), studentID);
        System.out.printf("|                                                                                                                        |\n");
        System.out.printf("+------------------------------------------------------------------------------------------------------------------------+\n");
        System.out.printf("Name: %s\n\n", name);
        System.out.printf("Course: %s\n\n", course);
        for(int i = 1; i <= semester; i++){
            int year;
            if(i%2 == 0){
                year = i/2;
            }else{
                year = (i+1)/2;
            }
            
            System.out.printf("+--------------------------------------------------------------------------------------------+---------------------------+\n");
            System.out.printf("| Year %d         Semester %d                                                                  |            Session To-Date|\n", year, i);
            System.out.printf("|                                                                                            |                           |\n");
            System.out.printf("|Module       Title                                                        Grade   Credits   |Factor      1.000          |\n");
            System.out.printf("|                                                                                            |Att Hrs     30.00   30.00  |\n");
            System.out.printf("|%6s       %50s             %s      6       |Cred Hours  30.00   30.00  |\n", "CE4701", "Computer Software 1", "A1");
            System.out.printf("|%6s       %50s             %s      6       |Non-Q hours 0.00    0.00   |\n", "CE4701", "Computer Software 1", "A1");
            System.out.printf("|%6s       %50s             %s      6       |QCS         117.60  117.60 |\n", "CE4701", "Computer Software 1", "A1");
            System.out.printf("|%6s       %50s             %s      6       |QCA         3.92    3.92   |\n", "CE4701", "Computer Software 1", "A1");
            System.out.printf("|%6s       %50s             %s      6       |                           |\n", "CE4701", "Computer Software 1", "A1");
            System.out.printf("+--------------------------------------------------------------------------------------------+---------------------------+\n");
        }
    }
    
    public double calculateQCA(){
        return 0;
    }
}