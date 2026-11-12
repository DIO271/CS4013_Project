import java.util.ArrayList;
import java.util.Scanner;

class RecordsSystemSimulation{

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        boolean more = true;

        ArrayList<Programme> programmes = new ArrayList<Programme>();
        
        while(more){
            System.out.println("A)dd R)egister Student G)enerate Transcript I)dentify Progression Status  Q)uit");
            String command = scanner.nextLine().toUpperCase();

            if(command.equals("A")){
                System.out.println("S)tudent M)odule P)rogramme");
                command = scanner.nextLine().toUpperCase();
                if(command.equals("S")){
                    System.out.println("Adding Student");
                }
                else if(command.equals("M")){
                    System.out.println("Input programme");
                    String line = scanner.nextLine().toUpperCase();
                    Programme chosenProgramme = new Programme("0000", "Null");
                    for (Programme programme : programmes) {
                        if(programme.getCode().equals(line)){
                            chosenProgramme = programme;
                            break;
                        }
                    }
                    if(chosenProgramme.getCode() == "0000"){
                        continue;
                    }
                    System.out.println("Input module code, module name, professor name, and semester");
                    line = scanner.nextLine();
                    chosenProgramme.addModule(new Module(line));
                }
                else if(command.equals("P")){
                    System.out.println("Input programme code and name");
                    String line = scanner.nextLine();
                    programmes.add(new Programme(line));
                }
            }
            else if(command.equals("R")){
                System.out.println("Registering Student");;
            }
            else if(command.equals("G")){
                System.out.println("Generating Transcript");;
            }
            else if(command.equals("I")){
                System.out.println("Identifying Progression Status");;
            }
            else if(command.equals("Q")){
                more = false;
            }
        }
    }
}