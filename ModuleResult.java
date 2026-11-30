/**
 * Class which represents a result achieved in a particular module
 * 
 * @author Mary O'Grady
 * @version 29/11/2026
 */
public class ModuleResult {
    private Module module;
    private double score;
    private String grade;
    public double qpv;

    /**
     * Constructor for objects of class ModuleResult
     * 
     * @param module - The module in which the result was achieved
     * @param score - The result (out of 100) achieved in the module
     */
    public ModuleResult(Module module, double score) {
        this.module = module;
        this.score = score;
        this.grade = calculateGrade(score);
    }

    /**
     * Method to get the module in which the result was achieved
     * 
     * @return - A reference to the module object representing the module in which the result was achieved
     */
    public Module getModule() {
        return module;
    }

    /**
     * Method to get the result achieved in the module
     * 
     * @return - The result achieved in the module as a double
     */
    public double getScore() {
        return score;
    }
    
    /**
     * Method to change the result and re-calculate the grade
     * 
     * @param score - the updated result (out of 100)
     */
    public void setScore(double score){
        this.score = score;
        this.grade = calculateGrade(score);
    }

    /**
     * Method to get the grade achieved in the module
     * 
     * @return - The grade achieved in the module as a String
     */
    public String getGrade() {
        return grade;
    }

    /**
     * Method to get the QPV of the grade achieved in the module
     * 
     * @return - The QPV of the grade achieved in the module as a double
     */
    public double getQPV() {
        return qpv;
    }

    /**
     * Method which sets the grade and qpv variables according to the result achieved in the module
     */
    public String calculateGrade(double score) {
        if (0 <= score && score < 30) {
            qpv = 0.00;
            return "F";
        } else if (30 <= score && score < 35) {
            qpv = 1.20;
            return "D2";
        } else if (35 <= score && score < 40) {
            qpv = 1.60;
            return "D1";
        } else if (40 <= score && score < 48) {
            qpv = 2.00;
            return "C3";
        } else if (48 <= score && score < 52) {
            qpv = 2.40;
            return "C2";
        } else if (52 <= score && score < 56) {
            qpv = 2.60;
            return "C1";
        } else if (56 <= score && score < 60) {
            qpv = 2.80;
            return "B3";
        } else if (60 <= score && score < 64) {
            qpv = 3.00;
            return "B2";
        } else if (64 <= score && score < 72) {
            qpv = 3.20;
            return "B1";
        } else if (72 <= score && score < 80) {
            qpv = 3.60;
            return "A2";
        } else if (80 <= score && score <= 100) {
            qpv = 4.00;
            return "A1";
        }
        return "NG";
    }
}