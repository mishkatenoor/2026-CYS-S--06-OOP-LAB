class abc{

    String name;
    private int age = 27;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }




}
public class ENCAPSULATION {
    static void main(String[] args) {
        abc d = new abc();
        d.name="Hafiz";
        System.out.println(d.name);
        System.out.println(d.getAge());

    }
}