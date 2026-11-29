import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Random;

public class Test {
    public static void main(String[] args) {
        Student me = new Student("Conor Heffernan", 25442872, 2, 1, new Programme("LM124", "Common Entry Mathematics"));
        System.out.println("Student Object Created");
        Random rng = new Random();
        try {
            Scanner input = new Scanner(new File("modules.csv"));
            System.out.println("File Opened");
            while (input.hasNext()) {
                String line = input.nextLine();
                String[] details = line.split(",");
                String code = details[1];
                String name = details[2];
                int year = Integer.parseInt(details[3]);
                int semester = Integer.parseInt(details[4]);
                String professor = details[5];
                int credits = Integer.parseInt(details[6]);
                System.out.println("Details Recorded");
                me.addResult(new Module(code, name, year, semester, professor, credits), 30 + rng.nextInt(71));
                System.out.println("Result Added");
            }
            me.printTranscript();
            System.out.println("Transcript Printed");
            input.close();
        } catch (FileNotFoundException e) {
            System.err.println("Error reading the modules.csv file\n" + e);
        }
    }
}