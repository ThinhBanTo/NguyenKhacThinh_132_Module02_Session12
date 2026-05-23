package Session11.b4;

public class Television extends Device implements Connectable {
    public Television(int id, String name) {
        super(id, name);
    }
    @Override
    public void TurnOn() {
        System.out.println("Đã bật nguồn Tivi");
    }
    public void TurnOff() {
        System.out.println("Đã tắt nguồn Tivi");
    }
    @Override
    public void connectWifi() {
        System.out.println("Đã kết nối wifi");
    }
}
