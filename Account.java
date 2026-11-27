
import java.util.ArrayList;

abstract public class Account {
    private String name;
    private String login;
    private static ArrayList<String> logins = new ArrayList<String>();
    private String password;
    private Programme programme;

    public Account(String name, Programme programme){
        this.name = name;
        this.login = "account" + Integer.toString(logins.size());
        logins.add(login);
        this.password = "ULpassword";
        this.programme = programme;
    }

    public String getName(){
        return name;
    }

    public Programme getProgramme(){
        return programme;
    }

    public String getLogin(){
        return login;
    }

    public boolean login(String password){
        if(password.equals(this.password)){
            System.out.println("Logged in");
            return true;
        }
        return false;
    }

    public void changePassword(String oldPassword, String newPassword){
        if(oldPassword.equals(this.password)){
            this.password = newPassword;
        }
    }

    @Override 
    public String toString(){
        return name + " Account";
    }
}
