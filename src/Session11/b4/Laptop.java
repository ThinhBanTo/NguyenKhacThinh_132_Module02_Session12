package Session11.b4;

public class Laptop extends Device implements Connectable,Chargeable {
    public Laptop(int id, String name) {
        super(id, name);
    }
    @Override
    public void TurnOn() {
        System.out.println("Đã bật nguồn Laptop");
    }
    public void TurnOff() {
        System.out.println("Đã tắt nguồn Laptop");
    }
    @Override
    public void charge() {
        System.out.println("Đang sạc...");
    }
    @Override
    public void connectWifi() {
        System.out.println("Đã kết nối wifi");
    }
}
