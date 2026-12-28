public abstract class Employee extends Person {

    protected int employeeID;
    protected int joiningYear;
    protected String jobTitle;

    // Five-argument constructor
    public Employee(String name, int year_of_birth,
                    int employeeID, int joiningYear,
                    String jobTitle) {

        super(name, year_of_birth);

        this.employeeID = employeeID;
        this.joiningYear = joiningYear;
        this.jobTitle = jobTitle;
    }

    // Abstract method
    public abstract double calcPay();

    @Override
    public String toString() {
        return super.toString() +
                "\nEmployee ID: " + employeeID +
                "\nJoining Year: " + joiningYear +
                "\nJob Title: " + jobTitle;
    }
}