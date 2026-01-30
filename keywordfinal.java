package Assignment4;

public class keywordfinal {

static abstract class Student {
    private int id;
    private String name;

    final int MAX_SEMESTER = 8;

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

    final void showRules() {
        System.out.println("Rules:");
        System.out.println("1. Maximum semesters allowed: " + MAX_SEMESTER);
        System.out.println("2. Maintain minimum attendance");
        System.out.println("3. Follow university regulations");
    }

    void displayDetails() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
    }
}

static class EngineeringStudent extends Student {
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

static class Main {
    public static void main(String[] args) {

        EngineeringStudent s = new EngineeringStudent(101, "Ramya", 85);

        s.displayDetails();
        System.out.println("Grade: " + s.calculateGrade());

        s.showRules();

    }
}

    
}
