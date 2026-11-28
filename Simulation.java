import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Random;

class Simulation{
    static ArrayList<Programme> programmes = new ArrayList<>();
    static ArrayList<Account> accounts = new ArrayList<>();
    static ArrayList<Student> students = new ArrayList<>();
    static Account loggedAccount = null;

    public static void main(String[] args){
        addDetails();
        Scanner scanner = new Scanner(System.in);
        boolean more = true;

        while(more){
            System.out.println("L)ogin  A)dd    R)egister Student    G)enerate Transcript    I)dentify Progression Status    Q)uit");
            String command = scanner.nextLine().toUpperCase();

            switch (command){

                case "L":
                    {
                        login(scanner);
                    }

                case "A":
                    {
                        System.out.println("M)odule P)rogramme");
                        command = scanner.nextLine().toUpperCase();
                        switch (command) {

                            case "M" :
                                {
                                    System.out.println("[Programme Code], [Module Code], [Module Name], [Year], [Semester], [Professor Name], [Credits]");
                                    String[] arguments = scanner.nextLine().split(",");
                                    String programmeCode = arguments[0].trim().toUpperCase();
                                    Programme programme = findProgramme(programmeCode);
                                    if(programme.getCode().equals("0000")){
                                        continue;
                                    }
                                    String code = arguments[1].trim().toUpperCase();
                                    String name = arguments[2].trim();
                                    int year = Integer.parseInt(arguments[3].trim());
                                    int semester = Integer.parseInt(arguments[4].trim());
                                    String profName = arguments[5].trim();
                                    int credits = Integer.parseInt(arguments[6].trim());
                                    programme.addModule(new Module(code, name, year, semester, profName, credits));
                                    break;
                                }

                            case "P":
                                {
                                    System.out.println("[Programme Code], [Programme Name]");
                                    String[] arguments = scanner.nextLine().split(",");
                                    String code = arguments[0].trim().toUpperCase();
                                    String name = arguments[1].trim();
                                    programmes.add(new Programme(code, name));
                                    break;
                                }
                        }
                        break;
                    }
                case "R":
                    {
                        System.out.println("[Student Name], [Student ID], [Year], [Semester], [Programme Code]");
                        String[] arguments = scanner.nextLine().split(",");
                        String name = arguments[0].trim();
                        int id = Integer.parseInt(arguments[1].trim());
                        int year = Integer.parseInt(arguments[2].trim());;
                        int semester = Integer.parseInt(arguments[3].trim());;
                        String programmeCode = arguments[4].trim().toUpperCase();
                        Programme programme = findProgramme(programmeCode);
                        if(programme.getCode().equals("0000")){
                            continue;
                        }
                        Student student = new Student(name, id, year, semester, programme);
                        programme.addStudent(student);
                        accounts.add(student);
                        break;
                    }

                case "G":
                    {
                        System.out.println("[Programme Code], [Student ID]");
                        String[] arguments = scanner.nextLine().split(",");
                        String programmeCode = arguments[0].trim().toUpperCase();
                        Programme programme = findProgramme(programmeCode);
                        if(programme.getCode().equals("0000")){
                            continue;
                        }
                        int id = Integer.parseInt(arguments[1].trim());
                        Student student = programme.getStudent(id);
                        student.printTranscript();
                        break;
                    }

                case "I":
                    {
                        System.out.println("[Programme Code], [Student ID]");
                        String[] arguments = scanner.nextLine().split(",");
                        String programmeCode = arguments[0].trim().toUpperCase();
                        Programme programme = findProgramme(programmeCode);
                        if(programme.getCode().equals("0000")){
                            continue;
                        }
                        int id = Integer.parseInt(arguments[1].trim());
                        Student student = programme.getStudent(id);
                        System.out.printf("\nPROGRESSION STATUS:\nYear %d, Semester %d\nPassing QCA: %.2f\nYour QCA:    %.2f\n",student.getYear(), student.getSemester(), programme.getPassingQCA(), student.calculateQCA(student.getYear(),student.getSemester()));
                        if(student.identifyProgressionStatus()){
                            System.out.println("You have passed.");
                        }
                        else{
                            System.out.println("You have not passed.");
                        }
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
        Programme chosenProgramme = new Programme("0000", "Null");
        for (Programme programme : programmes) {
            if(programme.getCode().trim().equalsIgnoreCase(programmeCode.trim())){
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

    public static void login(Scanner scanner){
        boolean done = false;
        while(!done){
            System.out.println("R)egister   L)ogin");
            String command = scanner.nextLine().toUpperCase();
            switch (command) {
                case "R":
                    {
                        System.out.println("[Name], [Login], [Password], [Programme Code]");
                        String[] arguments = scanner.nextLine().split(",");
                        String name =  arguments[0].trim();
                        String login =  arguments[1].trim();
                        String password =  arguments[2].trim();
                        String programmeCode = arguments[3].trim().toUpperCase();
                        Programme programme = findProgramme(programmeCode);
                        if(programme.getCode().equals("0000")){
                            continue;
                        }
                        accounts.add(new Faculty(name, programme, login, password));
                        done = true;
                        break;
                    }
                case "L":
                    {
                        System.out.println("[Login], [Password]");
                        String[] arguments = scanner.nextLine().split(",");
                        String login =  arguments[0].trim();
                        String password =  arguments[1].trim();
                        Account account = findAccount(login);
                        if(account.login(password)){
                            loggedAccount = account;
                        }
                        done = true;
                        break;
                    }
            }
        }
    }

    public static void addDetails(){
        Random rng = new Random();

        try{
            Scanner input = new Scanner(new File("programmes.csv"));
            while(input.hasNext()){
                String[] details = input.nextLine().split(",");
                String code = details[1].trim().toUpperCase();
                String name = details[2].trim();
                programmes.add(new Programme(code, name));
            }
            input.close();
        }catch (FileNotFoundException e){
            System.err.println("Error reading the modules.csv file\n" + e);
        }

        try{
            Scanner input = new Scanner(new File("students.csv"));
            while(input.hasNext()){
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
        }catch (FileNotFoundException e){
            System.err.println("Error reading the modules.csv file\n" + e);
        }

        try{
            Scanner input = new Scanner(new File("modules_lm124.csv"));
            while(input.hasNext()){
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
        }catch (FileNotFoundException e){
            System.err.println("Error reading the modules.csv file\n" + e);
        }
        
        try{
            Scanner input = new Scanner(new File("modules_lm121.csv"));
            while(input.hasNext()){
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
        }catch (FileNotFoundException e){
            System.err.println("Error reading the modules.csv file\n" + e);
        }
    }

}