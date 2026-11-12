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

            if(command.equals("A")){
                System.out.println("S)tudent M)odule P)rogramme");
                command = scanner.nextLine().toUpperCase();
                if(command.equals("S")){
                    System.out.println("Input student name: ");
                    String name = scanner.nextLine();
                    System.out.println("Input student id: ");
                    String id = scanner.nextLine();
                    System.out.println("Input year of study: ");
                    int year = scanner.nextInt();
                    System.out.println("Input programme code: ");
                    String programmeCode = scanner.nextLine().toUpperCase();
                    Programme programme = findProgramme(programmeCode);
                    if(programme.getCode().equals("0000")){
                        continue;
                    }
                    programme.addStudent(new Student(name, id, year, programme));
                }
                else if(command.equals("M")){
                    System.out.println("Input programme code: ");
                    String programmeCode = scanner.nextLine().toUpperCase();
                    Programme programme = findProgramme(programmeCode);
                    if(programme.getCode().equals("0000")){
                        continue;
                    }
                    System.out.println("Input module code: ");
                    String code = scanner.nextLine();
                    System.out.println("Input module name: ");
                    String name = scanner.nextLine();
                    System.out.println("Input professor name: ");
                    String profName = scanner.nextLine();
                    System.out.println("Input semester: ");
                    int semester = scanner.nextInt();
                    programme.addModule(new Module(code, name, profName, semester));
                }
                else if(command.equals("P")){
                    System.out.println("Input programme code: ");
                    String code = scanner.nextLine();
                    System.out.println("Input programme name: ");
                    String name = scanner.nextLine();
                    programmes.add(new Programme(code, name));
                }
            }
            else if(command.equals("R")){
                System.out.println("Input student name: ");
                String name = scanner.nextLine();
                System.out.println("Input student id: ");
                String id = scanner.nextLine();
                System.out.println("Input programme code: ");
                String programmeCode = scanner.nextLine().toUpperCase();
                Programme programme = findProgramme(programmeCode);
                if(programme.getCode().equals("0000")){
                    continue;
                }
                programme.addStudent(new Student(name, id, 1, programme));
            }
            else if(command.equals("G")){
                System.out.println("Generating Transcript");
            }
            else if(command.equals("I")){
                System.out.println("Input programme code: ");
                String programmeCode = scanner.nextLine().toUpperCase();
                Programme programme = findProgramme(programmeCode);
                if(programme.getCode().equals("0000")){
                    continue;
                }
                System.out.println("Input student id: ");
                String id = scanner.nextLine();
                Transcript studentTranscript = programme.getStudent(id).getTranscript();
                double QCP = studentTranscript.getQCP();
                if(QCP < programme.passingQCP){
                    System.out.println("You have not passed");
                }
                else{
                    System.out.println("You passed");
                }
            }
            else if(command.equals("Q")){
                more = false;
            }
        }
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