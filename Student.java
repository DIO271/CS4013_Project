public class Student{
    String name;
    String id;
    Transcript transcript;
    int year;
    Programme programme;

    public Student(String name, String id, int year, Programme programme) {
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