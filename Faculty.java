
import java.util.ArrayList;

public class Faculty extends Account{
    String name;
    String login;
    String password;
    Programme programme;
    ArrayList<Module> modules;

    public Faculty(String name, Programme programme, String login, String password){
        super(name, programme);
        this.login = login;
        this.password = password;
    }

    public void addToModule(Module module){
        if(modules.indexOf(module) == -1){
            modules.add(module);
        }
    }
}