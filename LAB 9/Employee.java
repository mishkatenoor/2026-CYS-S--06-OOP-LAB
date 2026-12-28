class Employee extends Person {

    protected int Emp_no;
    protected double pay;
    protected double house_rent;
    protected double medical_allow;

    // Default constructor
    Employee() {
        super();
        Emp_no = 0;
        pay = 0;
        house_rent = 0;
        medical_allow = 0;
    }

    // Parameterized constructor
    Employee(String name, String address, int Emp_no,
             double pay, double house_rent,
             double medical_allow) {

        super(name, address);

        this.Emp_no = Emp_no;
        this.pay = pay;
        this.house_rent = house_rent;
        this.medical_allow = medical_allow;
    }

    // Calculate salary
    double calcSalary() {

        double salary = pay
                + (pay * house_rent / 100)
                + (pay * medical_allow / 100);

        return salary;
    }
}