package Session10.b6;

public class Motorcycle extends MotorVehicle {
    public Motorcycle(String brand, int year, String fuelStype) {
        super(brand, year, fuelStype);
    }

    @Override
    public void startEngine() {
        System.out.println(brand+" (Motorcycle) engine starts: Brum Brum!");
    }
    public void doWheelie(){
        System.out.println(brand+" is doing a wheelie");
    }
}
