package Assignment4;

interface SportsParticipant {
    void playSport();
}

interface CulturalParticipant {
    void performActivity();
}

class Student {
    protected String name;
    protected int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    void calculateGrade() {
        System.out.println("Grade calculation");
    }
}

class AllRounderStudent extends Student
        implements SportsParticipant, CulturalParticipant {

    AllRounderStudent(String name, int marks) {
        super(name, marks);
    }

    @Override
    void calculateGrade() {
        System.out.println("AllRounder Student: " + name);

        if (marks >= 80)
            System.out.println("Grade: A");
        else if (marks >= 60)
            System.out.println("Grade: B");
        else
            System.out.println("Grade: C");
    }

    @Override
    public void playSport() {
        System.out.println(name + " plays Football");
    }

    @Override
    public void performActivity() {
        System.out.println(name + " performs Music");
    }
}

public class miusinginterfaces {
    public static void main(String[] args) {
        AllRounderStudent a = new AllRounderStudent("Ramya", 85);

        a.calculateGrade();
        a.playSport();
        a.performActivity();
    }
}
