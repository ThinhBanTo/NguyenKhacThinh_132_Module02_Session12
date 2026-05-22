package Session10.b6;

public class MotorVehicle extends Vehicle{
    protected String fuelStype;

    public MotorVehicle( String brand, int year, String fuelType) {
        super(brand, year);
        this.fuelStype = fuelType;
    }

    @Override
    public void showInfo(){
        super.showInfo();
        System.out.println("Fuel Type: "+fuelStype);
    }
}
