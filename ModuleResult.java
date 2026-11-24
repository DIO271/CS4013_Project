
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
    public double qpv;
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
    
    public double getQPV(){
        return qpv;
    }

    public String calculateGrade(double score){
         if(0 <= score && score < 30){
             qpv = 0.00;
             return "F";   
         }else if(30 <= score && score < 35){
             qpv = 1.20;
             return "D2";   
         }else if(35 <= score && score < 40){
             qpv = 1.60;
             return "D1";   
         }else if(40 <= score && score < 48){
             qpv = 2.00;
             return "C3";   
         }else if(48 <= score && score < 52){
             qpv = 2.40;
             return "C2";   
         }else if(52 <= score && score < 56){
             qpv = 2.60;
             return "C1";   
         }else if(56 <= score && score < 60){
             qpv = 2.80;
             return "B3";   
         }else if(60 <= score && score < 64){
             qpv = 3.00;
             return "B2";   
         }else if(64 <= score && score < 72){
             qpv = 3.20;
             return "B1";   
         }else if(72 <= score && score < 80){
             qpv = 3.60;
             return "A2";   
         }else if(80 <= score && score <= 100){
             qpv = 4.00;
             return "A1";   
         }
         return "NG";
    }
}