import java.util.HashMap;

public class Transcript{
    HashMap<Module, Double> grades;

    public Transcript() {
        grades = new HashMap<Module, Double>();   
    }

    public double getQCP(){
        return 4.0;
    }
}