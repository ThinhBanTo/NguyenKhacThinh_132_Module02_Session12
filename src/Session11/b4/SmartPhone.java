package Session11.b4;

public class SmartPhone extends Device implements Connectable,Chargeable {
    public SmartPhone(int id, String name) {
        super(id, name);
    }
    @Override
    public void TurnOn() {
        System.out.println("Đã bật nguồn điện thoại");
    }
    public void TurnOff() {
        System.out.println("Đã tắt nguồn điện thoại");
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
