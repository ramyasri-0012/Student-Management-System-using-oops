package Assignment4;
public class encapsulation {
    static class Student {

        private int rollNumber;
        private String name;
        private int semester;

        public void setRollNumber(int rollNumber) {
            if (rollNumber > 0) {
                this.rollNumber = rollNumber;
            } else {
                System.out.println("Roll number must be positive.");
            }
        }

        public int getRollNumber() {
            return rollNumber;
        }

        public void setName(String name) {
            if (name != null && !name.isEmpty()) {
                this.name = name;
            } else {
                System.out.println("Name cannot be empty.");
            }
        }

        public String getName() {
            return name;
        }

        public void setSemester(int semester) {
            if (semester > 0) {
                this.semester = semester;
            } else {
                System.out.println("Semester cannot be negative or zero.");
            }
        }

        public int getSemester() {
            return semester;
        }
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.setRollNumber(1);
        s.setName("Alice");
        s.setSemester(3);

        System.out.println("Roll: " + s.getRollNumber());
        System.out.println("Name: " + s.getName());
        System.out.println("Semester: " + s.getSemester());
    }

}
