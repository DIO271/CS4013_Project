
import java.util.ArrayList;

public class Faculty extends Account {
    private ArrayList<Module> modules;

    public Faculty(String name, Programme programme, String login, String password) {
        super(name, programme, login, password);
    }

    public void addToModule(Module module) {
        if (modules.indexOf(module) == -1) {
            modules.add(module);
        }
    }
}