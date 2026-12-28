import java.time.Year;

public class Administration extends Employee {

    public Administration(String name, int year_of_birth,
                          int employeeID, int joiningYear,
                          String jobTitle) {

        super(name, year_of_birth, employeeID,
                joiningYear, jobTitle);
    }

    // Setter
    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    // Getter
    public String getJobTitle() {
        return jobTitle;
    }

    // Implement abstract method
    @Override
    public double calcPay() {

        int years = Year.now().getValue() - joiningYear;

        return 5000 * years;
    }

    @Override
    public String toString() {
        return super.toString() +
                "\nSalary: " + calcPay();
    }
}