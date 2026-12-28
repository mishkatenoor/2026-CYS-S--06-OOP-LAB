import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // Three students
        Student s1 = new Student("Ali", 2005, 101, 2);
        Student s2 = new Student("Ahmed", 2004, 102, 4);
        Student s3 = new Student("Sara", 2005, 103, 3);

        // One administration staff
        Administration admin = new Administration(
                "Usman", 1985, 201, 2018, "Manager"
        );

        // Two faculty members
        Faculty f1 = new Faculty(
                "Ayesha", 1980, 301, 2016, "Professor"
        );

        Faculty f2 = new Faculty(
                "Hassan", 1988, 302, 2020, "Lecturer"
        );

        // Set faculty courses
        ArrayList<String> courses1 = new ArrayList<>();
        courses1.add("CS101");
        courses1.add("CS102");
        f1.setCourseList(courses1);

        ArrayList<String> courses2 = new ArrayList<>();
        courses2.add("CS201");
        courses2.add("CS202");
        f2.setCourseList(courses2);

        // Display students
        System.out.println("===== STUDENTS =====");
        s1.display();
        System.out.println();
        s2.display();
        System.out.println();
        s3.display();

        // Display administration
        System.out.println("\n===== ADMINISTRATION =====");
        admin.setJobTitle("Head of Department");
        System.out.println(admin);
        System.out.println("Getter: " + admin.getJobTitle());

        // Display faculty
        System.out.println("\n===== FACULTY =====");
        System.out.println(f1);
        System.out.println();
        System.out.println(f2);

        // Polymorphism
        System.out.println("\n===== POLYMORPHISM =====");

        Person[] people = {s1, s2, s3, admin, f1, f2};

        for (Person p : people) {
            System.out.println(p.toString());
            System.out.println("-------------------");
        }
    }
}