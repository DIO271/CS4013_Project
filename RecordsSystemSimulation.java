import java.util.ArrayList;
import java.util.Scanner;

class RecordsSystemSimulation{
    static ArrayList<Programme> programmes = new ArrayList<Programme>();

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        boolean more = true;

        while(more){
            System.out.println("A)dd    R)egister Student    G)enerate Transcript    I)dentify Progression Status    Q)uit");
            String command = scanner.nextLine().toUpperCase();

            switch (command){
                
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
                    programme.addStudent(new Student(name, id, year, semester, programme));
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
                    if(student.identifyProgressionStatus()){
                        System.out.println("You have not passed");
                    }
                    else{
                        System.out.println("You passed");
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
            if(programme.getCode().equals(programmeCode)){
                chosenProgramme = programme;
                break;
            }
        }
        return chosenProgramme;
    }
}