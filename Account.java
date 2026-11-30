import java.util.ArrayList;

/**
 * Account is an abstract class used for Student and Faculty.
 * 
 * @author Illia Dolia
 * @version 29/11/2026
*/

abstract public class Account {
    /**Account name.*/
    private String name;
    /**Account login. Used in the login method.*/
    private String login;
    /**List of logins. Used to check if the login is unique.*/
    private static ArrayList<String> logins = new ArrayList<String>();
    /**Account password. Used in the login method.*/
    private String password;
    /**Programme associated with this accout.*/
    private Programme programme;

    /**
     * Accoount constructor.
     * @param name Account name.
     * @param programme Programme associated with this accout.
     * @param login Account login. If login already exists, a number will be added to it to prevent duplicates.
     * @param password Account password.
     */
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

    /**
     * Returns account namme.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns programme associated with this account.
     */
    public Programme getProgramme() {
        return programme;
    }

    /**
     * Returns account login.
     */
    public String getLogin() {
        return login;
    }

    /**
     * Used to check if password matches the login.
     * @param password account password.
     * @return True if login is successful and false if password does not match the login.
     */
    public boolean login(String password) {
        if (password.equals(this.password)) {
            System.out.println("Logged in");
            return true;
        }
        return false;
    }

    /**
     * Lets the user change their account password. 
     * @param oldPassword password that will be compared to the current account password to verify that the user is the one to change the password.
     * @param newPassword new password that will be set if current password equals the entered old password.
     */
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
