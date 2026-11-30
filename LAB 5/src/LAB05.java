// TASK 1
//import java.util.Scanner;
//
//class dayType {
//    private String[] days = {
//            "Sunday", "Monday", "Tuesday", "Wednesday",
//            "Thursday", "Friday", "Saturday"
//    };
//
//    private int dayIndex;
//
//    dayType(String day) {
//        setDay(day);
//    }
//
//    void setDay(String day) {
//        for (int i = 0; i < days.length; i++) {
//            if (days[i].equalsIgnoreCase(day)) {
//                dayIndex = i;
//                return;
//            }
//        }
//        System.out.println("Invalid day!");
//        dayIndex = 0;
//    }
//
//    void printDay() {
//        System.out.println("Current Day: " + getDay());
//    }
//
//    String getDay() {
//        return days[dayIndex];
//    }
//
//    String nextDay() {
//        return days[(dayIndex + 1) % 7];
//    }
//
//    String previousDay() {
//        return days[(dayIndex + 6) % 7];
//    }
//
//    String addDays(int n) {
//        return days[(dayIndex + n % 7 + 7) % 7];
//    }
//}
//
//public class LAB05 {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//
//        System.out.print("Enter day: ");
//        String day = input.nextLine();
//
//        dayType d = new dayType(day);
//
//        d.printDay();
//        System.out.println("Next Day: " + d.nextDay());
//        System.out.println("Previous Day: " + d.previousDay());
//
//        System.out.print("Enter number of days to add: ");
//        int n = input.nextInt();
//
//        System.out.println("Day after adding: " + d.addDays(n));
//
//        input.close();
//    }
//}



//TASK 2
//import java.util.Scanner;
//
//class Walls {
//    private String flavor;
//    private int scoops;
//    private String coneType;
//    private int price;
//
//
//    Walls() {
//        flavor = "Vanilla";
//        scoops = 1;
//        coneType = "Sugar";
//        calculatePrice();
//    }
//
//
//    Walls(String flavor, int scoops, String coneType) {
//        this.flavor = flavor;
//        this.scoops = scoops;
//        this.coneType = coneType;
//        calculatePrice();
//    }
//
//    void calculatePrice() {
//        price = scoops * 75;
//
//        if (coneType.equalsIgnoreCase("Waffle")) {
//            price = price + 40;
//        }
//    }
//
//    void display() {
//        System.out.println("\n--- Ice Cream Bill ---");
//        System.out.println("Flavor: " + flavor);
//        System.out.println("Scoops: " + scoops);
//        System.out.println("Cone Type: " + coneType);
//        System.out.println("Total Price: Rs. " + price);
//    }
//}
//
//public class LAB05 {
//    public static void main(String[] args) {
//        Scanner input = new Scanner(System.in);
//
//        System.out.println("Available Flavors:");
//        System.out.println("1. Chocolate");
//        System.out.println("2. Vanilla");
//        System.out.println("3. Strawberry");
//        System.out.println("4. Mango");
//        System.out.println("5. Tutti Fruit");
//        System.out.println("6. Almond Crunch");
//        System.out.println("7. Coffee");
//
//        System.out.print("Enter flavor number: ");
//        int choice = input.nextInt();
//        input.nextLine();
//
//        String flavor;
//
//        switch (choice) {
//            case 1: flavor = "Chocolate"; break;
//            case 2: flavor = "Vanilla"; break;
//            case 3: flavor = "Strawberry"; break;
//            case 4: flavor = "Mango"; break;
//            case 5: flavor = "Tutti Fruit"; break;
//            case 6: flavor = "Almond Crunch"; break;
//            case 7: flavor = "Coffee"; break;
//            default:
//                System.out.println("Invalid choice!");
//                input.close();
//                return;
//        }
//
//        System.out.print("Enter number of scoops: ");
//        int scoops = input.nextInt();
//        input.nextLine();
//
//        System.out.print("Enter cone type (Sugar/Waffle): ");
//        String cone = input.nextLine();
//
//        Walls iceCream = new Walls(flavor, scoops, cone);
//        iceCream.display();
//
//        input.close();
//    }
//}
//
//


//TASK 3
//import java.util.Scanner;
//
//class Product {
//    private String name;
//    private int price;
//    private int quantity;
//
//    static int totalProduct = 0;
//
//
//    Product() {
//        name = "Unknown";
//        price = 0;
//        quantity = 0;
//        counter();
//    }
//
//
//    Product(String name, int price, int quantity) {
//        this.name = name;
//        this.price = price;
//        this.quantity = quantity;
//        counter();
//    }
//
//
//    static void counter() {
//        totalProduct++;
//    }
//
//    // Return total number of products created
//    static int countProduct() {
//        return totalProduct;
//    }
//
//
//    void getData() {
//        Scanner input = new Scanner(System.in);
//
//        System.out.print("Enter product name: ");
//        name = input.nextLine();
//
//        System.out.print("Enter product price: ");
//        price = input.nextInt();
//
//        System.out.print("Enter product quantity: ");
//        quantity = input.nextInt();
//    }
//
//    void display() {
//        System.out.println("Name: " + name);
//        System.out.println("Price: " + price);
//        System.out.println("Quantity: " + quantity);
//    }
//}
//
//public class LAB05 {
//    public static void main(String[] args) {
//        Product p1 = new Product();
//        Product p2 = new Product("Book", 500, 2);
//        Product p3 = new Product("Pen", 50, 5);
//        Product p4 = new Product("Bag", 1500, 1);
//        Product p5 = new Product("Pencil", 20, 10);
//
//        System.out.println("Total Products Created: "
//                + Product.countProduct());
//    }
//}




import java.util.Scanner;

class Book {
    private String title;
    private int shelfNumber;

    // Setter methods
    void setTitle(String title) {
        this.title = title;
    }

    void setShelfNumber(int shelfNumber) {
        this.shelfNumber = shelfNumber;
    }

    // Getter methods
    String getTitle() {
        return title;
    }

    int getShelfNumber() {
        return shelfNumber;
    }
}

public class LAB05 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Number of books:");
        int n = input.nextInt();
        input.nextLine();

        for (int i = 1; i <= n; i++) {
            Book b = new Book();

            System.out.println("Enter book title:");
            b.setTitle(input.nextLine());

            System.out.println("Enter shelf number:");
            b.setShelfNumber(input.nextInt());
            input.nextLine();

            System.out.println("Book Title: " + b.getTitle());
            System.out.println("Shelf Number: " + b.getShelfNumber());
        }

        input.close();
    }
}