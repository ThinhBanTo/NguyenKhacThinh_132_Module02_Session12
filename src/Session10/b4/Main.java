package Session10.b4;

public class Main {
    public static void main(String[] args) {
        Car c1= new Car();
        c1.accelerate();
        c1.printStatus();
        c1.accelerate(20);
        c1.printStatus();
        c1.accelerate(5,4);
        c1.printStatus();
    }
}
