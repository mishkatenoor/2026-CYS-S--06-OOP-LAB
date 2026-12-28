import java.util.ArrayList;
import java.time.Year;

public class Faculty extends Employee {

    private ArrayList<String> List_of_CourseId;

    public Faculty(String name, int year_of_birth,
                   int employeeID, int joiningYear,
                   String jobTitle) {

        super(name, year_of_birth, employeeID,
                joiningYear, jobTitle);

        List_of_CourseId = new ArrayList<>();
    }

    // Setter
    public void setCourseList(ArrayList<String> courses) {
        List_of_CourseId = new ArrayList<>(courses);
    }

    // Getter
    public ArrayList<String> getCourseList() {
        return List_of_CourseId;
    }

    // Implement abstract method
    @Override
    public double calcPay() {

        int years = Year.now().getValue() - joiningYear;

        return 4000 * years;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nCourses: " + List_of_CourseId +
                "\nSalary: " + calcPay();
    }
}