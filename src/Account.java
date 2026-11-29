import java.util.ArrayList;

abstract public class Account {
    protected String name;
    protected String login;
    protected static ArrayList<String> logins = new ArrayList<String>();
    protected String password;
    protected Programme programme;

    public Account(String name, Programme programme, String login, String password) {
        this.name = name;
        if (logins.indexOf(login) != -1) {
            this.login = login + Integer.toString(logins.size());
        } else {
            logins.add(login);
            this.login = login;
        }
        this.password = password;
        this.programme = programme;
    }

    public String getName() {
        return name;
    }

    public Programme getProgramme() {
        return programme;
    }

    public String getLogin() {
        return login;
    }

    public boolean login(String password) {
        if (password.equals(this.password)) {
            System.out.println("Logged in");
            return true;
        }
        return false;
    }

    public void changePassword(String oldPassword, String newPassword) {
        if (oldPassword.equals(this.password)) {
            this.password = newPassword;
        }
    }

    @Override
    public String toString() {
        return name + " Account";
    }
}
