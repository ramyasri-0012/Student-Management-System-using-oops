package Assignment4;

public class interfacereference {
interface SportsParticipant {
    void playSport();
}

static class Student {
    protected String name;

    Student(String name) {
        this.name = name;
    }
}

static class AllRounderStudent extends Student implements SportsParticipant {

    AllRounderStudent(String name) {
        super(name);
    }

    @Override
    public void playSport() {
        System.out.println(name + " plays Volleyball");
    }
}

public static void main(String[] args) {

    SportsParticipant sp;

    sp = new AllRounderStudent("Ramya");

    sp.playSport();
}

}
