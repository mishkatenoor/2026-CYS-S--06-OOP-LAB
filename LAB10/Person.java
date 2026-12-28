public class Person {

    protected String name;
    protected int year_of_birth;

    // Parameterized constructor
    public Person(String name, int year_of_birth) {
        this.name = name;
        this.year_of_birth = year_of_birth;
    }

    @Override
    public String toString() {
        return "Name: " + name +
                "\nYear of Birth: " + year_of_birth;
    }
}
