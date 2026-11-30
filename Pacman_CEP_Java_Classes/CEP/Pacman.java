public class Pacman {
    int x, y;
    int score;

    public Pacman(int x, int y) {
        this.x = x;
        this.y = y;
        score = 0;
    }

    public void move(char direction) {
        if (direction == 'w') {
            x--;
        } else if (direction == 's') {
            x++;
        } else if (direction == 'a') {
            y--;
        } else if (direction == 'd') {
            y++;
        }
    }
}
