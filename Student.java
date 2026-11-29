import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Student extends Account {
    final private int id;
    private int year;
    private int semester;
    private ArrayList<ModuleResult> grades;

    public Student(String name, int id, int year, int semester, Programme programme, String login, String password) {
        super(name, programme, login, password);
        this.id = id;
        this.year = year;
        this.semester = semester;
        this.grades = new ArrayList<>();
    }

    public Student(String name, int id, int year, int semester, Programme programme) {
        super(name, programme, name.split(" ")[0] + id, "ULpassword");
        this.id = id;
        this.year = year;
        this.semester = semester;
        this.grades = new ArrayList<>();
    }

    public int getID() {
        return id;
    }

    public int getYear() {
        return year;
    }

    public int getSemester() {
        return semester;
    }

    public void addResult(Module module, double score) {
        grades.add(new ModuleResult(module, score));
    }

    public boolean identifyProgressionStatus() {
        return (calculateQCA(year, semester) >= getProgramme().getPassingQCA());
    }

    public void printTranscript() {
        LocalDate date = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MMM/yyyy");

        System.out.printf(
                "+------------------------------------------------------------------------------------------------------------------------+\n");
        System.out.printf(
                "|                                     University of Limerick                                                             |\n");
        System.out.printf(
                "|                                                                                                                        |\n");
        System.out.printf(
                "|%s                          Student Full Transcript                                       %8d             |\n",
                date.format(formatter), id);
        System.out.printf(
                "|                                                                                                                        |\n");
        System.out.printf(
                "+------------------------------------------------------------------------------------------------------------------------+\n");
        System.out.printf("Name: %s\n\n", getName());
        System.out.printf("Course: %s - %s\n\n", getProgramme().getCode(), getProgramme().getName());
        for (int i = 1; i <= (2 * year - semester % 2); i++) {
            int year;
            int sem;
            if (i % 2 == 0) {
                year = i / 2;
                sem = 2;
            } else {
                year = (i + 1) / 2;
                sem = 1;
            }
            System.out.printf(
                    "+--------------------------------------------------------------------------------------------+---------------------------+\n");
            System.out.printf(
                    "| Year %d         Semester %d                                                                  |         Session    To-Date|\n",
                    year, sem);
            System.out.printf(
                    "|                                                                                            |                           |\n");
            System.out.printf(
                    "|Module       Title                                                        Grade   Credits   |QCA      %.2f       %.2f   |\n",
                    calculateQCA(year, sem), calculateCumulativeQCA(year, sem));
            System.out.printf(
                    "|                                                                                            |                           |\n");
            for (ModuleResult result : grades) {
                Module m = result.getModule();
                if (m.getYear() == year && m.getSemester() == sem) {
                    System.out.printf("|%-6s       %-50s             %-2s      %-2d      |                           |\n",
                            m.getCode(), m.getName(), result.getGrade(), m.getCredits());
                }
            }
            System.out.printf(
                    "+--------------------------------------------------------------------------------------------+---------------------------+\n\n");
        }
    }

    public double calculateCumulativeQCA(int year, int semester) {
        double total = 0.00;
        int sem = 2 * year - semester % 2;
        if (year == 1) {
            if (semester == 1) {
                return calculateQCA(1, 1);
            } else if (semester == 2) {
                total += calculateQCA(1, 1);
                total += calculateQCA(1, 2);
                return total / 2;
            }
        } else if (year == 2) {
            if (semester == 1) {
                return calculateQCA(2, 1);
            } else if (semester == 2) {
                total += calculateQCA(2, 1);
                total += calculateQCA(2, 2);
                return total / 2;
            }
        } else if (year == 3) {
            if (semester == 1) {
                total += calculateQCA(2, 1);
                total += calculateQCA(2, 2);
                total += 2 * calculateQCA(3, 1);
                return total / 4;
            } else if (semester == 2) {
                total += calculateQCA(2, 1);
                total += calculateQCA(2, 2);
                total += 2 * calculateQCA(3, 1);
                total += 2 * calculateQCA(3, 2);
                return total / 6;
            }
        } else if (year == 4) {
            if (semester == 1) {
                total += calculateQCA(2, 1);
                total += calculateQCA(2, 2);
                total += 2 * calculateQCA(3, 1);
                total += 2 * calculateQCA(3, 2);
                total += 2 * calculateQCA(4, 1);
                return total / 8;
            } else if (semester == 2) {
                total += calculateQCA(2, 1);
                total += calculateQCA(2, 2);
                total += 2 * calculateQCA(3, 1);
                total += 2 * calculateQCA(3, 2);
                total += 2 * calculateQCA(4, 1);
                total += 2 * calculateQCA(4, 2);
                return total / 10;
            }
        }
        return 0;
    }

    public double calculateQCA(int year, int semester) {
        double total = 0.00;
        int modules = 0;
        for (ModuleResult m : grades) {
            if (m.getModule().getYear() == year && m.getModule().getSemester() % 2 == semester % 2) {
                total += m.getQPV();
                modules++;
            }
        }
        if (modules > 0) {
            return total / modules;
        } else {
            return 0;
        }
    }
}