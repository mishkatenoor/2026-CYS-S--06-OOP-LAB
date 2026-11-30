
import java.util.Scanner;
import java.util.Random;

public class WalkingSimulation {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int aliX = 0, aliY = 0;
        int hasanX = 0, hasanY = 0;


        int obstacleX = 1;
        int obstacleY = 2;

        System.out.println("Starting:");
        System.out.println("Ali's Location = (0 : 0)");
        System.out.println("Hasan's Location = (0 : 0)");
        System.out.println("Hasan has Random Movement, Ali follows order");


        for (int i = 1; i <= 5; i++) {


            System.out.print("Ali: Where should I go? (^, v, <, >): ");
            char direction = input.next().charAt(0);

            int nextAliX = aliX;
            int nextAliY = aliY;

            if (direction == '^') {
                nextAliY++;
            } else if (direction == 'v') {
                nextAliY--;
            } else if (direction == '>') {
                nextAliX++;
            } else if (direction == '<') {
                nextAliX--;
            } else {
                System.out.println("Invalid direction. Ali stays in place.");
            }


            if (nextAliX == obstacleX && nextAliY == obstacleY) {
                System.out.println("Ali encounters a hurdle at (1 : 2)");
            } else {
                aliX = nextAliX;
                aliY = nextAliY;
            }


            int move = random.nextInt(4);

            int nextHasanX = hasanX;
            int nextHasanY = hasanY;

            if (move == 0) {
                nextHasanY++;
            } else if (move == 1) {
                nextHasanY--;
            } else if (move == 2) {
                nextHasanX++;
            } else {
                nextHasanX--;
            }


            if (nextHasanX == obstacleX && nextHasanY == obstacleY) {
                System.out.println("Hasan encounters a hurdle at (1 : 2)");
            } else {
                hasanX = nextHasanX;
                hasanY = nextHasanY;
            }

            
            System.out.println("Ali is at = (" + aliX + " : " + aliY + ")");
            System.out.println("Hasan is at = (" + hasanX + " : " + hasanY + ")");
            System.out.println("---------------------------");
        }

        input.close();
        System.out.println("Walking simulation finished.");
    }
}
