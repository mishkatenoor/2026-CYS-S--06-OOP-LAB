//QUESTION 1



//abstract class Pen {
//
//    abstract void write();
//
//    abstract void refill();
//}
//
//class BallPen extends Pen {
//
//    void write() {
//        System.out.println("Writing with pen");
//    }
//
//    void refill() {
//        System.out.println("Refilling the pen");
//    }
//}
//
//public class main {
//    public static void main(String[] args) {
//
//        BallPen p = new BallPen();
//
//        p.write();
//        p.refill();
//    }
//}




//QUESTION 2

//abstract class Pen {
//
//    abstract void write();
//
//    abstract void refill();
//}
//
//class FountainPen extends Pen {
//
//    void write() {
//        System.out.println("Writing with fountain pen");
//    }
//
//    void refill() {
//        System.out.println("Refilling fountain pen");
//    }
//
//    void changeNib() {
//        System.out.println("Changing the nib");
//    }
//}
//
//public class main {
//    public static void main(String[] args) {
//
//        FountainPen p = new FountainPen();
//
//        p.write();
//        p.refill();
//        p.changeNib();
//    }
//}




//QUESTION 3




//
//class Monkey {
//
//    void jump() {
//        System.out.println("Monkey is jumping");
//    }
//
//    void bite() {
//        System.out.println("Monkey is biting");
//    }
//}
//
//interface BasicAnimal {
//
//    void eat();
//
//    void sleep();
//}
//
//class Human extends Monkey implements BasicAnimal {
//
//    public void eat() {
//        System.out.println("Human is eating");
//    }
//
//    public void sleep() {
//        System.out.println("Human is sleeping");
//    }
//}
//
//public class main {
//    public static void main(String[] args) {
//
//        Human h = new Human();
//
//        h.jump();
//        h.bite();
//        h.eat();
//        h.sleep();
//    }
//}




//QUESTION 4



//abstract class Telephone {
//
//    abstract void ring();
//
//    abstract void lift();
//
//    abstract void disconnect();
//
//    void internet() {
//        System.out.println("Internet is available");
//    }
//}
//
//class SmartTelephone extends Telephone {
//
//    void ring() {
//        System.out.println("Smart telephone is ringing");
//    }
//
//    void lift() {
//        System.out.println("Call received");
//    }
//
//    void disconnect() {
//        System.out.println("Call disconnected");
//    }
//}
//
//public class main {
//    public static void main(String[] args) {
//
//        Telephone a = new SmartTelephone();
//
//        a.ring();
//        a.lift();
//        a.disconnect();
//        a.internet();
//    }
//}



//QUESTION 5



//class Monkey {
//
//    void jump() {
//        System.out.println("Monkey is jumping");
//    }
//
//    void bite() {
//        System.out.println("Monkey is biting");
//    }
//}
//
//interface BasicAnimal {
//
//    void eat();
//
//    void sleep();
//}
//
//class Human extends Monkey implements BasicAnimal {
//
//    @Override
//    void jump() {
//        System.out.println("Human is jumping");
//    }
//    @Override
//    void bite() {
//        System.out.println("Human is biting");
//    }
//    public void eat() {
//        System.out.println("Human is eating");
//    }
//    public void sleep() {
//        System.out.println("Human is sleeping");
//    }
//}
//public class main {
//    public static void main(String[] args) {
//
//        Monkey m = new Human();
//
//        m.jump();
//        m.bite();
//    }
//}





//QUESTION 6




//interface TVRemote {
//    void power();
//}
//
//interface SmartTVRemote extends TVRemote {
//    void Netflix();
//}
//
//class SmartTV implements SmartTVRemote {
//
//    public void power() {
//        System.out.println("TV ON/OFF");
//    }
//
//    public void Netflix() {
//        System.out.println("Netflix Opened");
//    }
//}
//
//public class main {
//    public static void main(String[] args) {
//
//        SmartTV s = new SmartTV();
//
//        s.power();
//        s.Netflix();
//    }
//}



//QUESTION 7





//interface TVRemote {
//    void turnon();
//    void turnoff();
//}
//
//class TV implements TVRemote {
//
//    public void turnon() {
//        System.out.println("TV is on");
//    }
//
//    public void turnoff() {
//        System.out.println("TV is off");
//    }
//}
//
//public class main {
//    public static void main(String[] args) {
//
//        TV v = new TV();
//
//        v.turnoff();
//        v.turnon();
//    }
//}