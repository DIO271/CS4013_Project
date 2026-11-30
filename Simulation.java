import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;
import java.nio.file.Paths;
/**
 * Simulation is a general class
 * that combines everything else into a console-like interface that allows the user to interact with the records system.
 * 
 * @author Illia Dolia, Dominik Runc, Mary O'Grady, Conor Heffernan
 * @version 29/11/2026
 */
class Simulation {
    static ArrayList<Programme> programmes = new ArrayList<Programme>();/**A list with existing programmes*/
    static ArrayList<Account> accounts = new ArrayList<Account>();/**A list with existing accounts*/
    static Account loggedAccount;/**Currently selected account */
    static Scanner scanner = new Scanner(System.in);/**Scanner object for user input */
    static String csvPath = "csv";/**Path used to open csv files */
    /**
     * The main method prompts the user to input one of the specified commands, and then input arguments depending on the command chosen. 
     * After this, arguments are used to perform actions like adding a module or generating a transcript
     */
    public static void main(String[] args) {
        boolean more = true;
        addDetails();
        accounts.add(new Faculty("Admin", new Programme("0", "null"), "admin", "admin"));
        login();

        while (more) {
            if (loggedAccount instanceof Faculty) {
                System.out.println(
                    "\n(A) Add    (R) Register Student    (G) Generate Transcript    (I) Identify Progression Status    (L) Log out    (Q) Quit");
            } else if (loggedAccount instanceof Student) {
                System.out.println(
                    "\n(G) Generate Transcript    (I) Identify Progression Status    (C) Calculate QCA    (L) Log out    (Q) Quit");
            }
            String command = scanner.nextLine().toUpperCase();

            switch (command) {
                case "A": {
                        if (loggedAccount instanceof Student) {
                            System.out.println("You have no permission to use this command");
                            continue;
                        }
                        System.out.println("(M) Module    (P) Programme    (G) Grade");
                        command = scanner.nextLine().toUpperCase();
                        switch (command) {

                            case "M": {
                                    String[] arguments = getInput(
                                            "Programme Code,Module Code,Module Name,Year,Semester,Professor Name,Credits"
                                            .split(","));
                                    if (arguments == null) {
                                        continue;
                                    }
                                    String programmeCode = arguments[0].toUpperCase();
                                    Programme programme = findProgramme(programmeCode);
                                    if (programme == null) {
                                        System.out.println("No such program exists");
                                        continue;
                                    }
                                    String code = arguments[1].toUpperCase();
                                    String name = arguments[2];
                                    int year = Integer.parseInt(arguments[3]);
                                    int semester = Integer.parseInt(arguments[4]);
                                    String profName = arguments[5];
                                    int credits = Integer.parseInt(arguments[6]);
                                    programme.addModule(new Module(code, name, year, semester, profName, credits));
                                    break;
                                }

                            case "P": {
                                    String[] arguments = getInput("Programme Code,Programme Name".split(","));
                                    if (arguments == null) {
                                        continue;
                                    }
                                    String code = arguments[0].toUpperCase();
                                    String name = arguments[1];
                                    programmes.add(new Programme(code, name));
                                    break;
                                }
                            case "G": {
                                    String[] arguments = getInput("Programme Code,Student ID,Module Code,Grade".split(","));
                                    if (arguments == null) {
                                        continue;
                                    }
                                    String programmeCode = arguments[0].toUpperCase();
                                    Programme programme = findProgramme(programmeCode);
                                    if (programme == null) {
                                        System.out.println("No such program exists");
                                        continue;
                                    }
                                    int studentId = Integer.parseInt(arguments[1]);
                                    Student student = programme.getStudent(studentId);
                                    if (student == null) {
                                        System.out.println("No such student exists");
                                        continue;
                                    }
                                    String moduleCode = arguments[2];
                                    Module module = programme.getModule(moduleCode);
                                    double grade = Double.parseDouble(arguments[3]);
                                    if(grade >= 0 && grade <= 100){
                                        student.addResult(module, grade);
                                    }else{
                                        System.out.println("Invalid Grade - Must be in the range [0,100]");
                                        continue;
                                    }
                                    break;
                                }
                        }
                        break;
                    }
                case "R": {
                        if (loggedAccount instanceof Student) {
                            System.out.println("You have no access to this command");
                            continue;
                        }
                        String[] arguments = getInput("Student Name,Student ID,Year,Semester,Programme Code".split(","));
                        if (arguments == null) {
                            continue;
                        }
                        String name = arguments[0];
                        int id = Integer.parseInt(arguments[1]);
                        int year = Integer.parseInt(arguments[2]);
                        ;
                        int semester = Integer.parseInt(arguments[3]);
                        ;
                        String programmeCode = arguments[4].toUpperCase();
                        Programme programme = findProgramme(programmeCode);
                        if (programme == null) {
                            System.out.println("No such program exists");
                            continue;
                        }
                        Student student = new Student(name, id, year, semester, programme);
                        programme.addStudent(student);
                        accounts.add(student);
                        break;
                    }

                case "G": {
                        if (loggedAccount instanceof Faculty) {
                            String[] arguments = getInput("Programme Code,Student ID".split(","));
                            if (arguments == null) {
                                continue;
                            }
                            String programmeCode = arguments[0].toUpperCase();
                            Programme programme = findProgramme(programmeCode);
                            if (programme == null) {
                                System.out.println("No such program exists");
                                continue;
                            }
                            int id = Integer.parseInt(arguments[1]);
                            Student student = programme.getStudent(id);
                            student.printTranscript();
                            break;
                        } else if (loggedAccount instanceof Student) {
                            Student current = (Student) loggedAccount;
                            current.printTranscript();
                            break;
                        }
                    }

                case "I": {
                        if (loggedAccount instanceof Faculty) {
                            String[] arguments = getInput("Programme Code,Student ID".split(","));
                            if (arguments == null) {
                                continue;
                            }
                            String programmeCode = arguments[0].toUpperCase();
                            Programme programme = findProgramme(programmeCode);
                            if (programme == null) {
                                System.out.println("No such program exists");
                                continue;
                            }
                            int id = Integer.parseInt(arguments[1]);
                            Student student = programme.getStudent(id);
                            System.out.println("Progression Status:");
                            System.out.printf("Passing QCA:   %.2f\n", programme.getPassingQCA());
                            System.out.printf("Student's QCA: %.2f\n", student.calculateQCA(student.getYear(),student.getSemester()));
                            if (student.identifyProgressionStatus()) {
                                System.out.println("Student has passed the current semester.");
                            } else {
                                System.out.println("Student has not passed the current semester");
                            }
                            break;
                        } else if (loggedAccount instanceof Student) {
                            Student current = (Student) loggedAccount;
                            System.out.println("Progression Status:");
                            System.out.printf("Passing QCA: %.2f\n", current.getProgramme().getPassingQCA());
                            System.out.printf("Your QCA:    %.2f\n", current.calculateQCA(current.getYear(),current.getSemester()));
                            if (current.identifyProgressionStatus()) {
                                System.out.println("You have passed.");
                            } else {
                                System.out.println("You have not passed.");
                            }
                            break;
                        }
                    }
                case "C": {
                        if (loggedAccount instanceof Faculty) {
                            System.out.println("You have no permission to use this command");
                            continue;
                        } else if (loggedAccount instanceof Student) {
                            Student current = (Student) loggedAccount;
                            System.out.println("(S) Semester    (O) Overall");
                            command = scanner.nextLine().toUpperCase();
                            switch (command) {
                                case "S": {
                                        String[] arguments = getInput("Year,Semester".split(","));
                                        if (arguments == null) {
                                            continue;
                                        }
                                        int year = Integer.parseInt(arguments[0]);
                                        int semester = Integer.parseInt(arguments[1]);
                                        if (year > current.getYear() || year < 1) {
                                            System.out.println("Not a valid year.");
                                            continue;
                                        } else if (semester < 1 || semester > 2) {
                                            System.out.println("Not a valid semester");
                                            continue;
                                        } else if (year == current.getYear() && semester > current.getSemester()) {
                                            System.out.println("You have not yet received results for this semester");
                                            continue;
                                        } else {
                                            System.out.printf("QCA for Year %d, Semester %d: %.2f\n", year, semester,
                                                current.calculateQCA(year, semester));
                                        }
                                        break;
                                    }
                                case "O": {
                                        System.out.printf("Overall QCA is: %.2f\n",
                                            current.calculateCumulativeQCA(current.getYear(), current.getSemester()));
                                        break;
                                    }
                            }
                        }
                        break;
                    }
                case "L": {
                        login();
                        break;
                    }
                case "Q": {
                        more = false;
                        break;
                    }
            }
        }
        scanner.close();
    }

    /**
     * Method used to find a programme object, given a programme code.
     * @param programmeCode Programme code inputted by the user.
     * @return If a programme with the specified code was found, returns the programme object. If no such programme exists - returns null.
     */
    public static Programme findProgramme(String programmeCode) {
        Programme chosenProgramme = null;
        for (Programme programme : programmes) {
            if (programme.getCode().equals(programmeCode)) {
                chosenProgramme = programme;
                break;
            }
        }
        return chosenProgramme;
    }

    /**
     * Method used to find an account object, given a login.
     * @param login Login inputted by the user.
     * @return If an account with the specified login was found, returns the account object. If no such account exists - returns null.
     */
    public static Account findAccount(String login) {
        Account chosenAccount = null;
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getLogin().equals(login)) {
                chosenAccount = accounts.get(i);
            }
        }
        return chosenAccount;
    }

    /**
     * Prompts user either to login, or register, if they are a member of faculty. 
     * Asks for password and login and then verifies if the password is correct for the provided login.
     * If log in is successful, sets chosenAccount to the account with the specified login.
     */
    public static void login() {
        boolean done = false;
        while (!done) {
            System.out.println("\n(R) Register as faculty    (L) Login");
            String command = scanner.nextLine().toUpperCase();
            switch (command) {
                case "R": {
                        String[] arguments = getInput("Name,Login,Password,Programme Code".split(","));
                        if (arguments == null) {
                            continue;
                        }
                        String name = arguments[0];
                        String login = arguments[1];
                        String password = arguments[2];
                        String programmeCode = arguments[3].toUpperCase();
                        Programme programme = findProgramme(programmeCode);
                        if (programme == null) {
                            System.out.println("No such program exists");
                            continue;
                        }
                        accounts.add(new Faculty(name, programme, login, password));
                        break;
                    }
                case "L": {
                        String[] arguments = getInput("Login,Password".split(","));
                        if (arguments == null) {
                            continue;
                        }
                        String login = arguments[0];
                        String password = arguments[1];
                        Account account = findAccount(login);
                        if (account == null) {
                            continue;
                        }

                        if (account.login(password)) {
                            loggedAccount = account;
                        }else{
                            System.out.println("Incorrect Password");
                            continue;
                        }
                        done = true;
                        break;
                    }
            }
        }
    }

    /**
     * Prints the argument format with the specified argument names. Takes input from the user, splits it into separate arguments and formats it.
     * @param argumentNames Argument names that will be printed as guidance for the user.
     * @return An array of strings with formatted arguments that the user has inputted. Returns null if the user did not enter the arguments correctly.
     */
    public static String[] getInput(String[] argumentNames) {
        String line = "";
        for (String name : argumentNames) {
            line += "[" + name + "], ";
        }
        System.out.println(line.substring(0, line.length() - 2));
        String[] arguments = scanner.nextLine().split(",");
        if (arguments.length < argumentNames.length) {
            System.out.println("Please input more arguments or separate them with commas");
            return null;
        }
        for (int i = 0; i < arguments.length; i++) {
            arguments[i] = arguments[i].trim();
        }
        return arguments;
    }

    /**
     * Acesses csv files.
     * @param name csv file name.
     * @return File object with the specified file name.
     */
    public static File getCsv(String name) {
        return new File(Paths.get(csvPath, name).toString());
    }

    /**
     * Method to provide details to the system before it asks for user input
     * 
     * The following is read from csv Files:
     *  The programmes LM121, LM123, and LM124
     *  The 2nd year students Conor, Mary, Illia, and Dominik
     *  The 4th year student Matthew
     *  The modules associated with the first 3 semesters of LM121 and LM124
     *  The modules associated with all semesters of LM123
     *  
     * (The grades are randomly generated each time on the interval [30,70] to show functionality for a range of different grades)
     * 
     * @author Conor Heffernan
     */
    public static void addDetails() {
        Random rng = new Random();
        String csv;
        csv = "programmes.csv";
        try {
            Scanner input = new Scanner(getCsv(csv));
            while (input.hasNext()) {
                String[] details = input.nextLine().split(",");
                String code = details[1].trim().toUpperCase();
                String name = details[2].trim();
                programmes.add(new Programme(code, name));
            }
            input.close();
        } catch (FileNotFoundException e) {
            System.err.printf("Error reading the %s file\n" + e, csv);
        }

        csv = "students.csv";
        try {
            Scanner input = new Scanner(getCsv(csv));
            while (input.hasNext()) {
                String[] details = input.nextLine().split(",");
                String name = details[1];
                int id = Integer.parseInt(details[2]);
                int year = Integer.parseInt(details[3]);
                int semester = Integer.parseInt(details[4]);
                Programme programme = findProgramme(details[5].trim());
                Student student = new Student(name, id, year, semester, programme);
                accounts.add(student);
                programme.addStudent(student);
            }
            input.close();
        } catch (FileNotFoundException e) {
            System.err.printf("Error reading the %s file\n" + e, csv);
        }

        csv = "modules_lm124.csv";
        try {
            Scanner input = new Scanner(getCsv(csv));
            while (input.hasNext()) {
                String line = input.nextLine();
                String[] details = line.split(",");
                String code = details[1];
                String name = details[2];
                int year = Integer.parseInt(details[3]);
                int semester = Integer.parseInt(details[4]);
                String professor = details[5];
                int credits = Integer.parseInt(details[6]);
                Module module = new Module(code, name, year, semester, professor, credits);
                programmes.get(0).addModule(module);
                programmes.get(0).getStudent(25442872).addResult(module, 30.00 + rng.nextInt(71));
                programmes.get(0).getStudent(25447955).addResult(module, 30.00 + rng.nextInt(71));

            }
            input.close();
        } catch (FileNotFoundException e) {
            System.err.printf("Error reading the %s file\n" + e, csv);
        }

        csv = "modules_lm121.csv";
        try {
            Scanner input = new Scanner(getCsv(csv));
            while (input.hasNext()) {
                String line = input.nextLine();
                String[] details = line.split(",");
                String code = details[1];
                String name = details[2];
                int year = Integer.parseInt(details[3]);
                int semester = Integer.parseInt(details[4]);
                String professor = details[5];
                int credits = Integer.parseInt(details[6]);
                Module module = new Module(code, name, year, semester, professor, credits);
                programmes.get(1).addModule(module);
                programmes.get(1).getStudent(25464183).addResult(module, 30.00 + rng.nextInt(71));
                programmes.get(1).getStudent(25426974).addResult(module, 30.00 + rng.nextInt(71));

            }
            input.close();
        } catch (FileNotFoundException e) {
            System.err.printf("Error reading the %s file\n" + e, csv);
        }

        csv = "modules_lm123.csv";
        try {
            Scanner input = new Scanner(getCsv(csv));
            while (input.hasNext()) {
                String line = input.nextLine();
                String[] details = line.split(",");
                String code = details[1];
                String name = details[2];
                int year = Integer.parseInt(details[3]);
                int semester = Integer.parseInt(details[4]);
                String professor = details[5];
                int credits = Integer.parseInt(details[6]);
                Module module = new Module(code, name, year, semester, professor, credits);
                programmes.get(2).addModule(module);
                programmes.get(2).getStudent(25555555).addResult(module, 30.00 + rng.nextInt(71));

            }
            input.close();
        } catch (FileNotFoundException e) {
            System.err.printf("Error reading the %s file\n" + e, csv);
        }
    }

}