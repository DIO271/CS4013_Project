import java.util.ArrayList;

/**
 * Faculty is a class that implements the Account class. It models the faculty, which is distinct from students and has more privileges.
 * 
 * @author Illia Dolia, Dominik Runc
 * @version 29/11/2026
 */
public class Faculty extends Account {
    /**Modules that the Faculty is associated with*/
    private ArrayList<Module> modules;

    /**
     * Faculty constructor. Calls superclass' constructor.
     * @param name faculty account name.
     * @param programme programme associated with the faculty account.
     * @param login faculty account login.
     * @param password faculty account password.
     */
    public Faculty(String name, Programme programme, String login, String password) {
        super(name, programme, login, password);
    }

    /**
     * Adds the specified module to the faculty account, if it wasn't already added.
     * @param module Module that needs to be added to the faculty account.
     */
    public void addToModule(Module module) {
        if (modules.indexOf(module) == -1) {
            modules.add(module);
        }
    }
}