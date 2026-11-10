public class Student{
    String name;
    Transcript transcript;
    int year;
    Programme programme;

    public Student(String name, int year, Programme programme) {
        this.name = name;
        transcript = new Transcript();
        this.year = year;
        this.programme = programme;
    }
}