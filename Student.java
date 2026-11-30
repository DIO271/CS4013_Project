import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

/**
 * Class which represents a University of Limerick student
 * 
 * @author Conor Heffernan
 * @version 29/11/2026
 */
public class Student extends Account {
    final private int id;
    private int year;
    private int semester;
    private ArrayList<ModuleResult> grades;

    /**
     * Full-Argument Constructor for objects of type Student
     * 
     * @param name - The student's name
     * @param id - The student's ID number
     * @param year - The student's current year of study
     * @param semester - The student's current semester
     * @param programme - The programme in which the tudent is enrolled
     * @param login - The login used by the student to log into the system
     * @param password - The password used by the student to log into the system
     */
    public Student(String name, int id, int year, int semester, Programme programme, String login, String password) {
        super(name, programme, login, password);
        this.id = id;
        this.year = year;
        this.semester = semester;
        this.grades = new ArrayList<>();
    }

    /**
     * Five-Argument Constructor for objects of type Student
     * 
     * @param name - The student's name
     * @param id - The student's ID number
     * @param year - The student's current year of study
     * @param semester - The student's current semester
     * @param programme - The programme in which the tudent is enrolled
     */
    public Student(String name, int id, int year, int semester, Programme programme) {
        super(name, programme, name.split(" ")[0] + id, "ULpassword");
        this.id = id;
        this.year = year;
        this.semester = semester;
        this.grades = new ArrayList<>();
    }

    /**
     * Method to get the student's name
     * 
     * @return - The student's name as a String
     */
    public String getName(){
        return name;
    }
   
    /**
     * Method to get the student's ID number
     * 
     * @return - The student's ID number as an int
     */
    public int getID() {
        return id;
    }

    /**
     * Method to get the student's current year of study
     * 
     * @return - The student's current year of study as an int
     */
    public int getYear() {
        return year;
    }

    /**
     * Method to get the student's current semester
     * 
     * @return - The student's current semester as an int
     */
    public int getSemester() {
        return semester;
    }

    /**
     * Method which adds a module result method to the student's record
     * (If the student already has a result stored for that module, it will instead replace the score and re-calculate the grade)
     * 
     * @param module - The module in which the result was achieved
     * @param score - The result achieved
     */
    public void addResult(Module module, double score) {
        for(ModuleResult result: grades){
            if(result.getModule().equals(module)){
                result.setScore(score);
                return;
            }
        }
        grades.add(new ModuleResult(module, score));
    }

    /**
     * Method to determine if the student has passed the most recent semester
     * 
     * @return - true if their QCA meets the requirements, false if it does not 
     */
    public boolean identifyProgressionStatus() {
        return (calculateQCA(year, semester) >= getProgramme().getPassingQCA());
    }

    /**
     * Method which prints a simplified version of a UL Student Transcript based on the student's results to the terminal window
     */
    public void printTranscript() {
        LocalDate date = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MMM/yyyy");

        System.out.printf(
                "+------------------------------------------------------------------------------------------------------------------------+\n");
        System.out.printf(
                "|                                     University of Limerick                                                             |\n");
        System.out.printf(
                "|                                                                                                                        |\n");
        System.out.printf(
                "|%s                          Student Full Transcript                                       %8d             |\n",
                date.format(formatter), id);
        System.out.printf(
                "|                                                                                                                        |\n");
        System.out.printf(
                "+------------------------------------------------------------------------------------------------------------------------+\n");
        System.out.printf("Name: %s\n\n", getName());
        System.out.printf("Course: %s - %s\n\n", getProgramme().getCode(), getProgramme().getName());
        for (int i = 1; i <= (2 * year - semester % 2); i++) {
            int year;
            int sem;
            if (i % 2 == 0) {
                year = i / 2;
                sem = 2;
            } else {
                year = (i + 1) / 2;
                sem = 1;
            }
            System.out.printf(
                    "+--------------------------------------------------------------------------------------------+---------------------------+\n");
            System.out.printf(
                    "| Year %d         Semester %d                                                                  |         Session    To-Date|\n",
                    year, sem);
            System.out.printf(
                    "|                                                                                            |                           |\n");
            System.out.printf(
                    "|Module       Title                                                        Grade   Credits   |QCA      %.2f       %.2f   |\n",
                    calculateQCA(year, sem), calculateCumulativeQCA(year, sem));
            System.out.printf(
                    "|                                                                                            |                           |\n");
            for (ModuleResult result : grades) {
                Module m = result.getModule();
                if (m.getYear() == year && m.getSemester() == sem) {
                    System.out.printf("|%-6s       %-50s             %-2s      %-2d      |                           |\n",
                            m.getCode(), m.getName(), result.getGrade(), m.getCredits());
                }
            }
            System.out.printf(
                    "+--------------------------------------------------------------------------------------------+---------------------------+\n\n");
        }
    }

    /**
     * Method which calculates a student's overall QCA after a certain amount of semesters
     * The following weightings are used: 
     * 1st Year QCA: * 0,
     * 2nd Year QCA: * 1,
     * 3rd Year QCA: * 2,
     * 4th Year QCA: * 2
     * If the student is in 1st Year, it will instead just return their 1st Year QCA
     * 
     * @param year - The year to calculate the overall QCA for 
     * @param semester - The semester to calculate the overall QCA for
     */
    public double calculateCumulativeQCA(int year, int semester) {
        double total = 0.00;
        if (year == 1) {
            if (semester == 1) {
                return calculateQCA(1, 1);
            } else if (semester == 2) {
                total += calculateQCA(1, 1);
                total += calculateQCA(1, 2);
                return total / 2;
            }
        } else if (year == 2) {
            if (semester == 1) {
                return calculateQCA(2, 1);
            } else if (semester == 2) {
                total += calculateQCA(2, 1);
                total += calculateQCA(2, 2);
                return total / 2;
            }
        } else if (year == 3) {
            if (semester == 1) {
                total += calculateQCA(2, 1);
                total += calculateQCA(2, 2);
                total += 2 * calculateQCA(3, 1);
                return total / 4;
            } else if (semester == 2) {
                total += calculateQCA(2, 1);
                total += calculateQCA(2, 2);
                total += 2 * calculateQCA(3, 1);
                total += 2 * calculateQCA(3, 2);
                return total / 6;
            }
        } else if (year == 4) {
            if (semester == 1) {
                total += calculateQCA(2, 1);
                total += calculateQCA(2, 2);
                total += 2 * calculateQCA(3, 1);
                total += 2 * calculateQCA(3, 2);
                total += 2 * calculateQCA(4, 1);
                return total / 8;
            } else if (semester == 2) {
                total += calculateQCA(2, 1);
                total += calculateQCA(2, 2);
                total += 2 * calculateQCA(3, 1);
                total += 2 * calculateQCA(3, 2);
                total += 2 * calculateQCA(4, 1);
                total += 2 * calculateQCA(4, 2);
                return total / 10;
            }
        }
        return 0;
    }

    /**
     * Method to calculate a student's QCA for a specific semester
     * 
     * @param year - The year to calculate the QCA for 
     * @param semester - The semester to calculate the QCA for
     */
    public double calculateQCA(int year, int semester) {
        double total = 0.00;
        int modules = 0;
        for (ModuleResult m : grades) {
            if (m.getModule().getYear() == year && m.getModule().getSemester() % 2 == semester % 2) {
                total += m.getQPV();
                modules++;
            }
        }
        if (modules > 0) {
            return total / modules;
        } else {
            return 0;
        }
    }
}