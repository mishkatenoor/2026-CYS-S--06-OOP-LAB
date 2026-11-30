public class GameBoard {
    int size = 5;

    public void display(Pacman p, Ghost g, Food f) {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (p.x == i && p.y == j) {
                    System.out.print("P ");
                } else if (g.x == i && g.y == j) {
                    System.out.print("G ");
                } else if (f.x == i && f.y == j && !f.eaten) {
                    System.out.print("F ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
}
