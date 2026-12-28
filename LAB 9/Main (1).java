public class Main {

    public static void main(String[] args) {

        // Create Employee object
        Employee e1 = new Employee(
                "Ali",
                "Lahore",
                101,
                50000,
                20,
                10
        );

        // Create Faculty object
        Faculty f1 = new Faculty(
                "Ahmed",
                "Islamabad",
                102,
                60000,
                20,
                10,
                "Professor",
                "Computer Engineering",
                18
        );

        // Display Employee information
        System.out.println("EMPLOYEE DETAILS");

        System.out.println("Name: " + e1.name);
        System.out.println("Address: " + e1.address);
        System.out.println("Employee Number: " + e1.Emp_no);
        System.out.println("Salary: " + e1.calcSalary());

        // Display Faculty information
        System.out.println("\nFACULTY DETAILS");

        System.out.println("Name: " + f1.name);
        System.out.println("Address: " + f1.address);
        System.out.println("Employee Number: " + f1.Emp_no);
        System.out.println("Designation: " + f1.designation);
        System.out.println("Department: " + f1.department);
        System.out.println("Education Years: " + f1.years_of_education);

        System.out.println("Faculty Salary: " + f1.calcSalary());
    }
}