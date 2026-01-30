package Assignment4;

abstract class Student {
    private int id;
    private String name;

    static String universityName;

    static {
        universityName = "XYZ University";
    }

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    abstract double calculateGrade();

    void displayDetails() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
    }

    static void displayUniversityName() {
        System.out.println("University Name: " + universityName);
    }
}

class EngineeringStudent extends Student {
    private int marks;

    public EngineeringStudent(int id, String name, int marks) {
        super(id, name);
        this.marks = marks;
    }

    @Override
    double calculateGrade() {
        return marks / 10.0;
    }
}

public class StaticKeywordDemo {
    public static void main(String[] args) {

        EngineeringStudent s1 = new EngineeringStudent(101, "Ramya", 85);
        EngineeringStudent s2 = new EngineeringStudent(102, "Anu", 90);

        Student.displayUniversityName();

        System.out.println("\nStudent 1 Details:");
        s1.displayDetails();
        System.out.println("Grade: " + s1.calculateGrade());

        System.out.println("\nStudent 2 Details:");
        s2.displayDetails();
        System.out.println("Grade: " + s2.calculateGrade());

        System.out.println("\nChanging University Name...\n");
        Student.universityName = "ABC University";

        Student.displayUniversityName();
    }
}
