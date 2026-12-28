import java.util.Scanner;

//public class Main {
//    public static void main(String[] args) {
//
//        Scanner input = new Scanner(System.in);
//
//        System.out.print("Enter minutes: ");
//        int minutes = input.nextInt();
//
//        double hours = minutes / 60.0;
//
//        System.out.println("Hours = " + hours);
//    }
//}




import java.util.Scanner;

//public class Main {
//    public static void main(String[] args) {
//
//        Scanner input = new Scanner(System.in);
//
//        System.out.print("Enter minutes: ");
//        int minutes = input.nextInt();
//
//        int a = minutes / 60;
//        int b = minutes%60;
//
//
//
//        System.out.println(a+ ":"+b);
//    }
//}
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] arr = {2, 4, 5, 3, 6, 32, 78, 6, 54, 9, 8, 12};

        Scanner sc = new Scanner(System.in);


        System.out.println("Enter start index");
        int s = sc.nextInt();

        System.out.println("Enter end index");
        int e = sc.nextInt();

        System.out.println("Enter increment");
        int I = sc.nextInt();

        for (int i = s; i < e; i +=I) {
            System.out.println(arr[i]);
        }
    }
}