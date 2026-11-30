public class Main {
    public static void main(String[] args) {

        JTime t1 = new JTime(2, 10, 15);
        JTime t2 = new JTime(2, 12, 20);

        int seconds = t1.elapsedSeconds(t2);
        System.out.println("Elapsed seconds: " + seconds);


        JTime difference = t1.elapsedTime(t2);
        System.out.print("Elapsed time: ");
        difference.display();

        JTime t3 = new JTime(3665);
        System.out.print("Time from 3665 seconds: ");
        t3.display();
    }
}

