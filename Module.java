/**
 * Class which represents a university Module
 * 
 * @author Conor Heffernan, Mary O'Grady
 * @version 29/11/2026
 */
public class Module {
    String code;
    String name;
    String professor;
    int year;
    int semester;
    int credits;

    /**
     * Constructor for objects of type module
     * 
     * @param code - The module code e.g. CS4013
     * @param name - The module name
     * @param year - The year in which the module is taken
     * @param semester - The Semester in ehich the module is taken
     * @param professor - The Professor's/Module Leader's name
     * @param credits - The number of credits awarded upon completion of the module
     */
    Module(String code, String name, int year, int semester, String professor, int credits) {
        this.code = code;
        this.name = name;
        this.year = year;
        this.semester = semester;
        this.professor = professor;
        this.credits = credits;
    }

    /**
     * Method to get the module code
     * 
     * @return - the module code as a String
     */
    public String getCode() {
        return code;
    }

    /**
     * Method to get the module name
     * 
     * @return - the module name as a String
     */
    public String getName() {
        return name;
    }

    /**
     * Method to get the year in which the module is taken 
     * 
     * @return - the year in which the module is taken as an int
     */
    public int getYear() {
        return year;
    }

    /**
     * Method to get the semester in which the module is taken 
     * 
     * @return - the semester in which the module is taken as an int
     */
    public int getSemester() {
        return semester;
    }
    
    /**
     * Method to get the name of the module's Professor/Module Leader
     * 
     * @return - the name of the module's Professor/Module Leader as a String
     */
    public String getProfessor() {
        return professor;
    }

    /**
     * Method to get the number of credits awarded upon completion of the module
     * 
     * @return - the number of credits awarded upon completion of the module as an int
     */
    public int getCredits() {
        return credits;
    }

    @Override
    public boolean equals(Object obj){
        if(obj == null || !(obj instanceof Module)){
            return false;
        }else{
            Module other = (Module) obj;
            return this.code.equals(other.getCode()) &&
                   this.name.equals(other.getName()) &&
                   this.year == other.getYear() &&
                   this.semester == other.getSemester() &&
                   this.professor.equals(other.getProfessor()) &&
                   this.credits == other.getCredits();
        }
    }
}