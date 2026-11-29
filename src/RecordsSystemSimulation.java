import java.util.ArrayList;
import java.util.Scanner;

class RecordsSystemSimulation{
    static ArrayList<Programme> programmes = new ArrayList<Programme>();
    static ArrayList<Account> accounts = new ArrayList<Account>();
    static Account loggedAccount;
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        boolean more = true;
        accounts.add(new Faculty("Admin", new Programme("0", "null"), "admin", "admin"));
        login();

        while(more){
            if(loggedAccount instanceof Faculty){
                System.out.println("A)dd    R)egister Student    G)enerate Transcript    I)dentify Progression Status   L)og out    Q)uit");
            }
            else if (loggedAccount instanceof Student){
                System.out.println("G)enerate Transcript    I)dentify Progression Status    L)og out    Q)uit");
            }
            String command = scanner.nextLine().toUpperCase();

            switch (command){
                case "A":
                {
                    if(loggedAccount instanceof Student){
                        System.out.println("You have no permission to use this command");
                        continue;
                    }
                    System.out.println("M)odule P)rogramme G)rade");
                    command = scanner.nextLine().toUpperCase();
                    switch (command) {

                        case "M" :
                        {
                            String[] arguments = getInput("Programme Code,Module Code,Module Name,Year,Semester,Professor Name,Credits".split(","));
                            if(arguments == null){
                                continue;
                            }
                            String programmeCode = arguments[0].toUpperCase();
                            Programme programme = findProgramme(programmeCode);
                            if(programme == null){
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

                        case "P":
                        {
                            String[] arguments = getInput("Programme Code,Programme Name".split(","));
                            if(arguments == null){
                                continue;
                            }
                            String code = arguments[0].toUpperCase();
                            String name = arguments[1];
                            programmes.add(new Programme(code, name));
                            break;
                        }
                        case "G":
                        {
                            String[] arguments = getInput("Programme Code,Student ID,Module Code,Grade".split(","));
                            if(arguments == null){
                                continue;
                            }
                            String programmeCode = arguments[0].toUpperCase();
                            Programme programme = findProgramme(programmeCode);
                            if(programme == null){
                                System.out.println("No such program exists");
                                continue;
                            }
                            int studentId = Integer.parseInt(arguments[1]);
                            Student student = programme.getStudent(studentId);
                            String moduleCode = arguments[2];
                            Module module = programme.getModule(moduleCode);
                            double grade = Double.parseDouble(arguments[3]);
                            student.addResult(module, grade);
                            break;
                        }
                    }
                    break;
                }
                case "R":
                {
                    if(loggedAccount instanceof Student){
                        System.out.println("You have no access to this command");
                        continue;
                    }
                    String[] arguments = getInput("Student Name,Student ID,Year,Semester,Programme Code".split(","));
                    if(arguments == null){
                        continue;
                    }
                    String name = arguments[0];
                    int id = Integer.parseInt(arguments[1]);
                    int year = Integer.parseInt(arguments[2]);;
                    int semester = Integer.parseInt(arguments[3]);;
                    String programmeCode = arguments[4].toUpperCase();
                    Programme programme = findProgramme(programmeCode);
                    if(programme == null){
                        System.out.println("No such program exists");
                        continue;
                    }
                    Student student = new Student(name, id, year, semester, programme);
                    programme.addStudent(student);
                    accounts.add(student);
                    break;
                }
                
                case "G":
                {
                    String[] arguments = getInput("Programme Code,Student ID".split(","));
                    if(arguments == null){
                        continue;
                    }
                    String programmeCode = arguments[0].toUpperCase();
                    Programme programme = findProgramme(programmeCode);
                    if(programme == null){
                        System.out.println("No such program exists");
                        continue;
                    }
                    int id = Integer.parseInt(arguments[1]);
                    Student student = programme.getStudent(id);
                    student.printTranscript();
                    break;
                }
                
                case "I":
                {
                    String[] arguments = getInput("Programme Code,Student ID".split(","));
                    if(arguments == null){
                        continue;
                    }
                    String programmeCode = arguments[0].toUpperCase();
                    Programme programme = findProgramme(programmeCode);
                    if(programme == null){
                        System.out.println("No such program exists");
                        continue;
                    }
                    int id = Integer.parseInt(arguments[1]);
                    Student student = programme.getStudent(id);
                    if(student.identifyProgressionStatus()){
                        System.out.println("You passed.");
                    }
                    else{
                        System.out.println("You have not passed.");
                    }
                    break;
                }
                case "L":{
                    login();
                    break;
                }
                case "Q":
                {
                    more = false;
                    break;
                }
            }
        }
        scanner.close();
    }

    public static Programme findProgramme(String programmeCode){
        Programme chosenProgramme = null;
        for (Programme programme : programmes) {
            if(programme.getCode().equals(programmeCode)){
                chosenProgramme = programme;
                break;
            }
        }
        return chosenProgramme;
    }

    public static Account findAccount(String login){
        Account chosenAccount = null;
        for (int i = 0; i < accounts.size(); i++) {
            if(accounts.get(i).getLogin().equals(login)){
                chosenAccount = accounts.get(i);
            }
        }
        return chosenAccount;
    }

    public static void login(){
        boolean done = false;
        while(!done){
            System.out.println("R)egister as faculty   L)ogin");
            String command = scanner.nextLine().toUpperCase();
            switch (command) {
                case "R":
                {
                    String[] arguments = getInput("Name,Login,Password,Programme Code".split(","));
                    if(arguments == null){
                        continue;
                    }
                    String name =  arguments[0];
                    String login =  arguments[1];
                    String password =  arguments[2];
                    String programmeCode = arguments[3].toUpperCase();
                    Programme programme = findProgramme(programmeCode);
                    if(programme == null){
                        System.out.println("No such program exists");
                        continue;
                    }
                    accounts.add(new Faculty(name, programme, login, password));
                    done = true;
                    break;
                }
                case "L":
                {
                    String[] arguments = getInput("Login,Password".split(","));
                    if(arguments == null){
                        continue;
                    }
                    String login =  arguments[0];
                    String password =  arguments[1];
                    Account account = findAccount(login);
                    if(account == null){
                        continue;
                    }

                    if(account.login(password)){
                        loggedAccount = account;
                    }
                    done = true;
                    break;
                }
            }
        }
    }

    public static String[] getInput(String[] argumentNames){
        String line = "";
        for (String name : argumentNames){
            line += "[" + name + "], ";
        }
        System.out.println(line.substring(0, line.length() - 2));
        String[] arguments = scanner.nextLine().split(",");
        if(arguments.length < argumentNames.length){
            System.out.println("Please input more arguments or separate them with commas");
            return null;
        }
        for (int i = 0; i < arguments.length; i++) {
            arguments[i] = arguments[i].trim();
        }
        return arguments;
    }
}