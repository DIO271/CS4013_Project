public class Programme{
    Module[] modules;
    String name;
    String programmeCode;

    public Programme(String programmeCode, String name) {
        this.programmeCode = programmeCode;
        this.name = name;
    }

    public Programme(String line) {
        System.out.println("No proper constructor");
    }

    public String getCode(){
        return "1234";
    }

    public void addModule(Module module){
        System.out.println("Adding module");
    }

    public String toString(){
        return name;
    }
}