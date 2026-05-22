package Session10.b4;

public class Car {
    static public int currentSpeed=0;
    public void accelerate(){
        System.out.println("Car accelerates by default: +10 km/h");
        currentSpeed+=10;
    }
    public void accelerate(int speed){
        System.out.println("Car accelerates by " + speed + " km/h");
        currentSpeed+=speed;
    }
    public void accelerate(int speed, int seconds){
        System.out.println("Car accelerates " + speed*seconds + " km/h (speed x time)");
        currentSpeed+=speed*seconds;
    }
    void printStatus(){
        System.out.println("Current Speed: " + currentSpeed+" km/h");
    }
}