package Session11.b4;

import java.util.ArrayList;
import java.util.Scanner;


public class Main {
    public static int choice, choice0;
    public static Scanner sc = new Scanner(System.in);
    public static ArrayList<Device> devices = new ArrayList<>();

    public static void menu() {
        System.out.println("1. Nhập danh sách thiết bị");
        System.out.println("2. Hiển thị danh sách thiết bị và sử dụng");
        System.out.println("3. Thoát");
        System.out.print("Lựa chọn của bạn: ");
        int choice = Integer.parseInt(sc.nextLine());
    }

    public static void task1() {
        System.out.println("--- NHẬP VÀO DANH SÁCH CÁC THIẾT BỊ (Nhập Stop để dừng) ---");
        while (true) {
            System.out.println();
            System.out.print("Loại thiết bị (SmartPhone/Laptop/Television): ");
            String typeDevice = sc.nextLine();

            if (typeDevice.equalsIgnoreCase("Stop")) {
                System.out.println("=> Nhập danh sách thành công !");
                break;
            }

            System.out.print("Tên: ");
            String name = sc.nextLine();
            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());
            if (typeDevice.equalsIgnoreCase("smartphone")) devices.add(new SmartPhone(id, name));
            else if (typeDevice.equalsIgnoreCase("laptop")) devices.add(new Laptop(id, name));
            else if (typeDevice.equalsIgnoreCase("television")) devices.add(new Television(id, name));
        }
    }

    public static void task21() {
        System.out.println("--- HIỂN THỊ DANH SÁCH CÁC THIẾT BỊ ---");
        for (Device device : devices) {
            System.out.println();
            System.out.println("Thông tin:");

            String typeDevice = sc.nextLine();
            if (device instanceof SmartPhone) typeDevice = "smartphone";
            else if (device instanceof Laptop) typeDevice = "laptop";
            else if (device instanceof Television) typeDevice = "television";

            device.showInfo();
            System.out.println("Thiết bị: " + typeDevice);
        }
    }

    public static void menu2() {
        System.out.println("1. Bật/Tắt thiết bị");
        System.out.println("2. Kiểm tra sạc");
        System.out.println("3. Kiểm tra kết nối mạng");
        System.out.println("4. Thoát");
        System.out.print("Lựa chọn của bạn: ");
        int choice0 = Integer.parseInt(sc.nextLine());
    }

    public static void task22() {
        System.out.println("Bắt đầu sử dụng thiết bị:");
        boolean checkTurn = false, checkCharge = false, checkWifi = false;
    }
}
