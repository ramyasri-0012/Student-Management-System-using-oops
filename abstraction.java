package Assignment4;

abstract class Student {
    private int id;
    private String name;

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
        System.out.println("Student ID: " + getId());
        System.out.println("Student Name: " + getName());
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

public class abstraction {
    public static void main(String[] args) {
        EngineeringStudent s = new EngineeringStudent(101, "Ramya", 85);

        s.displayDetails();
        System.out.println("Grade: " + s.calculateGrade());
    }
}
