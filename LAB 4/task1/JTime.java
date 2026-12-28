public class JTime {
    int hour;
    int minute;
    int second;


    public JTime() {
        hour = 0;
        minute = 0;
        second = 0;
    }


    public JTime(int h, int m, int s) {
        hour = h;
        minute = m;
        second = s;
    }


    public JTime(JTime t) {
        hour = t.hour;
        minute = t.minute;
        second = t.second;
    }


    public JTime(int totalSeconds) {
        hour = totalSeconds / 3600;
        minute = (totalSeconds % 3600) / 60;
        second = totalSeconds % 60;
    }
    public int toSeconds() {
        return hour * 3600 + minute * 60 + second;
    }

    public int elapsedSeconds(JTime other) {
        return Math.abs(this.toSeconds() - other.toSeconds());
    }


    public JTime elapsedTime(JTime other) {
        int difference = elapsedSeconds(other);
        return new JTime(difference);
    }


    public void display() {
        System.out.printf("%02d:%02d:%02d%n", hour, minute, second);
    }
}

