package Assignment4;

interface SportsParticipant {
    void playSport();
}

interface CulturalParticipant {
    void performActivity();
}

class Student {
    String name;

    Student(String name) {
        this.name = name;
    }
}

class CollegeStudent extends Student
        implements SportsParticipant, CulturalParticipant {

    CollegeStudent(String name) {
        super(name);
    }

    @Override
    public void playSport() {
        System.out.println(name + " plays Cricket");
    }

    @Override
    public void performActivity() {
        System.out.println(name + " performs Dance");
    }
}

public class interfaceformi {
    public static void main(String[] args) {
        CollegeStudent s = new CollegeStudent("Ramya");

        s.playSport();
        s.performActivity();
    }
}
