package Assignment4;

public class latebinding {
    static class Student {
        protected String name;
        protected int marks;

        Student(String name, int marks) {
            this.name = name;
            this.marks = marks;
        }

        void calculateGrade() {
            System.out.println("Student grade calculation");
        }
    }

    static class EngineeringStudent extends Student {

        EngineeringStudent(String name, int marks) {
            super(name, marks);
        }

        @Override
        void calculateGrade() {
            System.out.println("Engineering Student: " + name);
            if (marks >= 75)
                System.out.println("Grade: A");
            else
                System.out.println("Grade: B");
        }
    }

    static class MedicalStudent extends Student {

        MedicalStudent(String name, int marks) {
            super(name, marks);
        }

        @Override
        void calculateGrade() {
            System.out.println("Medical Student: " + name);
            if (marks >= 80)
                System.out.println("Grade: Distinction");
            else
                System.out.println("Grade: Pass");
        }
    }

    interface SportsParticipant {
        void playSport();
    }

    interface CulturalParticipant {
        void performActivity();
    }

    static class AllRounderStudent extends Student
            implements SportsParticipant, CulturalParticipant {

        AllRounderStudent(String name, int marks) {
            super(name, marks);
        }

        @Override
        void calculateGrade() {
            System.out.println("AllRounder Student: " + name);
            if (marks >= 85)
                System.out.println("Grade: A+");
            else
                System.out.println("Grade: A");
        }

        public void playSport() {
            System.out.println(name + " plays Basketball");
        }

        public void performActivity() {
            System.out.println(name + " performs Dance");
        }
    }

    public static void main(String[] args) {

        Student s;

        s = new EngineeringStudent("Ram", 78);
        s.calculateGrade();

        s = new MedicalStudent("Sita", 82);
        s.calculateGrade();

        s = new AllRounderStudent("Ramya", 90);
        s.calculateGrade();
    }

}
