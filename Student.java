public class Student{
    private String name;
    private int id;
    private Transcript transcript;
    private int year;
    private Programme programme;

    public Student(String name, int id, int year, Programme programme) {
        this.name = name;
        this.id = id;
        transcript = new Transcript();
        this.year = year;
        this.programme = programme;
    }

    public Transcript getTranscript(){
        return transcript;
    }
}