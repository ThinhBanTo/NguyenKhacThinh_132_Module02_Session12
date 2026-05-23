package Session11.b4;

public abstract class Device {
    protected int id;
    protected String name;

    public Device(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public abstract void TurnOn();
    public abstract void TurnOff();

    public void showInfo(){
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}
