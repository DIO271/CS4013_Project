
/**
 * Write a description of class ModuleResult here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class ModuleResult
{
    private Module module;
    private double score;
    private String grade;
    /**
     * Constructor for objects of class ModuleResult
     */
    public ModuleResult(Module module, double score){
        this.module = module;
        this.score = score;
        this.grade = calculateGrade(score);
    }
    
    public Module getModule(){
        return module;
    }
    
    public double getScore(){
        return score;
    }
    
    public String getGrade(){
        return grade;
    }

    public String calculateGrade(double score){
         if(0 <= score && score < 30){
             return "F";   
         }else if(30 <= score && score < 35){
             return "D2";   
         }else if(35 <= score && score < 40){
             return "D1";   
         }else if(40 <= score && score < 48){
             return "C3";   
         }else if(48 <= score && score < 52){
             return "C2";   
         }else if(52 <= score && score < 56){
             return "C1";   
         }else if(56 <= score && score < 60){
             return "B3";   
         }else if(60 <= score && score < 64){
             return "B2";   
         }else if(64 <= score && score < 72){
             return "B1";   
         }else if(72 <= score && score < 80){
             return "A2";   
         }else if(80 <= score && score <= 100){
             return "A1";   
         }
         return "NG";
    }
}