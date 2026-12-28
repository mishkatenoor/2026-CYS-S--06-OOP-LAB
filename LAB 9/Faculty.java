class Faculty extends Employee {

    protected String designation;
    protected String department;
    protected int years_of_education;

    // Default constructor
    Faculty() {
        super();
        designation = "";
        department = "";
        years_of_education = 0;
    }

    // Parameterized constructor
    Faculty(String name, String address, int Emp_no,
            double pay, double house_rent,
            double medical_allow, String designation,
            String department, int years_of_education) {

        super(name, address, Emp_no, pay,
                house_rent, medical_allow);

        this.designation = designation;
        this.department = department;
        this.years_of_education = years_of_education;
    }

    // Overriding calcSalary()
    @Override
    double calcSalary() {

        double salary = super.calcSalary();

        if (years_of_education == 16) {
            salary = salary + 1500;
        }
        else if (years_of_education == 18) {
            salary = salary + 2000;
        }
        else if (years_of_education > 18) {
            salary = salary + 3000;
        }

        return salary;
    }
}