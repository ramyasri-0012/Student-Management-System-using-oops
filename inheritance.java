package Assignment4;

public class inheritance {
    static class Student {
        protected int rollNumber;
        protected String name;

        Student(int rollNumber, String name) {
            this.rollNumber = rollNumber;
            this.name = name;
        }

        void calculateGrade() {
            System.out.println("Grade calculation");
        }
    }

    static class EngineeringStudent extends Student {
        private int internalMarks;
        private int externalMarks;

        EngineeringStudent(int rollNumber, String name, int internalMarks, int externalMarks) {
            super(rollNumber, name);
            this.internalMarks = internalMarks;
            this.externalMarks = externalMarks;
        }

        @Override
        void calculateGrade() {
            int total = internalMarks + externalMarks;

            System.out.println("Engineering Student: " + name);
            if (total >= 90)
                System.out.println("Grade: A");
            else if (total >= 75)
                System.out.println("Grade: B");
            else
                System.out.println("Grade: C");
        }
    }

    static class MedicalStudent extends Student {
        private int theoryMarks;
        private int practicalMarks;

        MedicalStudent(int rollNumber, String name, int theoryMarks, int practicalMarks) {
            super(rollNumber, name);
            this.theoryMarks = theoryMarks;
            this.practicalMarks = practicalMarks;
        }

        @Override
        void calculateGrade() {
            int total = theoryMarks + practicalMarks;

            System.out.println("Medical Student: " + name);
            if (total >= 85)
                System.out.println("Grade: Distinction");
            else if (total >= 70)
                System.out.println("Grade: First Class");
            else
                System.out.println("Grade: Pass");
        }
    }

    public static void main(String[] args) {
        EngineeringStudent eng = new EngineeringStudent(1, "Ram", 45, 50);
        eng.calculateGrade();

        MedicalStudent med = new MedicalStudent(2, "Sita", 40, 45);
        med.calculateGrade();
    }

}
