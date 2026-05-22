package Session10.b6;


import java.util.ArrayList;
import java.util.Scanner;

public class VehicleApp {
    public static Scanner input = new Scanner(System.in);
    public static int choice;
    public static boolean flag=false;
    public static ArrayList<Vehicle> vehicles = new  ArrayList<>();
    public static String InEnd = "-----------------------------------------------------";

    public static void Menu() {
        System.out.print("========= VEHICLE MANAGEMENT MENU =========\n" +
                "1. Hiển thị thông tin tất cả phương tiện\n" +
                "2. Kiểm tra Overriding: startEngine()\n" +
                "3. Kiểm tra Overloading: move()\n" +
                "4. Kiểm tra đa hình runtime (Vehicle array/list)\n" +
                "5. Gọi hành vi đặc trưng của từng loại\n" +
                "6. Thêm phương tiện mới\n" +
                "7. Thoát\n"+
                "======================================================\n" +
                "Lựa chọn của bạn: ");
        choice = Integer.parseInt(input.nextLine());
    }

    public static void Task() {
        if (choice < 0 || choice > 7) {
            System.out.println(InEnd);
            System.out.println("Bạn chỉ được phép chọn từ 1-7, vui lòng thử lại !");
            System.out.println(InEnd);
            return;
        }
        switch (choice) {
            case 7:
                System.out.println(InEnd);
                System.out.println("Tạm biệt !");
                System.out.println(InEnd);
                System.exit(0);
            case 1:
                System.out.println(InEnd);
                if (!flag) {
                    System.out.println("Bạn chưa thêm bất kì phương tiện nào, vui lòng chọn 6 !");
                    System.out.println(InEnd);
                    break;
                }
                System.out.println("--- THÔNG TIN PHƯƠNG TIỆN ---");
                for (Vehicle vehicle : vehicles) {
                    vehicle.showInfo();
                    System.out.println();
                }
                System.out.println(InEnd);
                break;
            case 2:
                System.out.println(InEnd);
                if (!flag) {
                    System.out.println("Bạn chưa thêm bất kì phương tiện nào, vui lòng chọn 6 !");
                    System.out.println(InEnd);
                    break;
                }
                System.out.println("--- OVERRIDING: startEngine() ---");
                for (Vehicle vehicle : vehicles) {
                    vehicle.startEngine();
                }
                System.out.println(InEnd);
                break;
            case 3:
                System.out.println(InEnd);
                if (!flag) {
                    System.out.println("Bạn chưa thêm bất kì phương tiện nào, vui lòng chọn 6 !");
                    System.out.println(InEnd);
                    break;
                }
                System.out.println("--- OVERLOADING: move() ---");
                for (Vehicle vehicle : vehicles) {
                    vehicle.move();
                    System.out.print("Chọn tốc độ mới cho xe: ");
                    int speed = Integer.parseInt(input.nextLine());
                    vehicle.move(speed);
                    System.out.println();
                }
                System.out.println(InEnd);
                break;
            case 4:
                System.out.println(InEnd);
                if (!flag) {
                    System.out.println("Bạn chưa thêm bất kì phương tiện nào, vui lòng chọn 6 !");
                    System.out.println(InEnd);
                    break;
                }
                System.out.println("--- POLYMORPHISM RUNTIME ---");
                for (Vehicle vehicle : vehicles) {
                    vehicle.startEngine();
                }
                System.out.println(InEnd);
                break;
            case 5:
                System.out.println(InEnd);
                if (!flag) {
                    System.out.println("Bạn chưa thêm bất kì phương tiện nào, vui lòng chọn 6 !");
                    System.out.println(InEnd);
                    break;
                }
                System.out.println("--- HÀNH VI ĐẶC TRƯNG TỪNG LOẠI ---");
                for (Vehicle vehicle : vehicles) {
                    //dung instanceof xem nó là class con nào
                    if (vehicle instanceof Car) ((Car) vehicle).openTrunk();
                    else if (vehicle instanceof Motorcycle) ((Motorcycle) vehicle).doWheelie();
                    else if (vehicle instanceof Truck) ((Truck) vehicle).loadCargo();
                }
                System.out.println(InEnd);
                break;
            case 6:
                System.out.println(InEnd);
                System.out.println("--- THÊM PHƯƠNG TIỆN MỚI (Điền Stop để dừng)---");
                while(true) {
                    System.out.print("Loại (car/motorcycle/truck): ");
                    String carType= input.nextLine();
                    if (carType.contains("Stop")) {
                        System.out.println("=> Dừng thành công, đã cập nhật danh sách các phương tiện !");
                        break;
                    }
                    System.out.print("Brand: ");
                    String brand = input.nextLine();
                    System.out.print("Year: ");
                    int year = Integer.parseInt(input.nextLine());
                    System.out.print("Fuel Type: ");
                    String fuelType = input.nextLine();
                    System.out.println();

                    if (carType.contains("car")) vehicles.add(new Car(brand,year,fuelType));
                    else if(carType.contains("truck")) vehicles.add(new Truck(brand,year,fuelType));
                    else if(carType.contains("motorcycle")) vehicles.add(new Motorcycle(brand,year,fuelType));
                    flag=true;
                }
                break;
        }
    }
    public static void main(String[] args) {
        while (true) {
            Menu();
            Task();
        }
    }
}
