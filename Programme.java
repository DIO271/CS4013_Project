import java.rmi.StubNotFoundException;
import java.util.ArrayList;
/**
 * Class which represents a programme of study in UL
 * 
 * @author Dominik Runc, Illia Dolia
 * @version 29/11/2026
 */
public class Programme {
    private String name;
    private String programmeCode;
    private ArrayList<Student> students;
    private ArrayList<Module> modules;
    private double passingQCA = 2.0;

    /**
     * Two-Argument Constructor for objects of type Programme
     * 
     * @param programmeCode - The programme code e.g. LM121
     * @param name - The name of the programme
     */
    public Programme(String programmeCode, String name) {
        this.programmeCode = programmeCode;
        this.name = name;
        students = new ArrayList<Student>();
        modules = new ArrayList<Module>();
    }

    /**
     * Full-Argument Constructor for objects of type Programme
     * 
     * @param programmeCode - The programme code e.g. LM121
     * @param name - The name of the programme
     * @param passingQCA - The minimum QCA needed to pass each semester of the programme
     */
    public Programme(String programmeCode, String name, double passingQCA) {
        this.programmeCode = programmeCode;
        this.name = name;
        students = new ArrayList<Student>();
        modules = new ArrayList<Module>();
        this.passingQCA = passingQCA;
    }

    /**
     * Method to get the programme code
     * 
     * @return - The programme code as a String
     */
    public String getCode() {
        return programmeCode;
    }

    /**
     * method to get the programme name
     * 
     * @return - The programme name as a String
     */
    public String getName() {
        return name;
    }

    /**
     * Method to find a student enrolled in the programme by their ID
     * 
     * @param studentID - The given ID to find the student
     * @return - A reference to the Student object which matches to the given ID
     */
    public Student getStudent(int studentId) {
        for (Student student : students) {
            if (student.getID() == studentId) {
                return student;
            }
        }
        return null;
    }

    /**
     * Method to find a module in the programme by its code
     * 
     * @param moduleCode - The given code to find the module
     * @return - A reference to the Student object which matches to the given ID
     */
    public Module getModule(String moduleCode) {
        for (Module module : modules) {
            if (module.getCode().equals(moduleCode)) {
                return module;
            }
        }
        return null;
    }

    /**
     * Method to add a module to the programme
     * 
     * @param module - The module to add
     */
    public void addModule(Module module) {
        modules.add(module);
    }

    /**
     * Method to enrol a student in the programme
     * 
     * @param module - The student to enrol
     */
    public void addStudent(Student student) {
        students.add(student);
    }

    /**
     * Method to get the passing QCA of the programme
     * 
     * @return - The minimum QCA needed to pass each semester of the programme
     */
    public double getPassingQCA() {
        return passingQCA;
    }
}