import java.util.Scanner;

public class PacmanGame {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Pacman pacman = new Pacman(0, 0);
        Ghost ghost = new Ghost(4, 4);
        Food food = new Food(2, 2);
        GameBoard board = new GameBoard();

        boolean gameRunning = true;

        System.out.println("WELCOME TO PACMAN GAME!");
        System.out.println("P = Pacman");
        System.out.println("G = Ghost");
        System.out.println("F = Food");
        System.out.println("Use W, A, S, D to move.");
        System.out.println("Collect food and avoid the ghost.");

        while (gameRunning) {
            board.display(pacman, ghost, food);

            System.out.println("Score: " + pacman.score);
            System.out.print("Enter direction (W/A/S/D) or Q to quit: ");

            char direction = input.next().toLowerCase().charAt(0);

            if (direction == 'q') {
                gameRunning = false;
                break;
            }

            pacman.move(direction);

            if (pacman.x < 0 || pacman.x >= 5 ||
                pacman.y < 0 || pacman.y >= 5) {
                System.out.println("You hit the wall! Game Over.");
                break;
            }

            if (pacman.x == food.x && pacman.y == food.y && !food.eaten) {
                pacman.score += 10;
                food.eaten = true;
                System.out.println("Food collected! +10 points");
            }

            ghost.move();

            if (pacman.x == ghost.x && pacman.y == ghost.y) {
                System.out.println("Ghost caught Pacman! Game Over.");
                break;
            }

            if (food.eaten) {
                System.out.println("Congratulations! You Win!");
                gameRunning = false;
            }
        }

        System.out.println("Final Score: " + pacman.score);
        System.out.println("Thanks for playing!");

        input.close();
    }
}
