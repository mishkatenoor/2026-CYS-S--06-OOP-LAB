public class Student extends Person {

    private int studentID;
    private int enrolledSemester;

    // Four-argument constructor
    public Student(String name, int year_of_birth,
                   int studentID, int enrolledSemester) {

        super(name, year_of_birth);

        this.studentID = studentID;
        this.enrolledSemester = enrolledSemester;
    }

    public void display() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nStudent ID: " + studentID +
                "\nEnrolled Semester: " + enrolledSemester;
    }
}