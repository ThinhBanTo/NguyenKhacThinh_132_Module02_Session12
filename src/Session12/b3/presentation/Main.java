package Session12.b3.presentation;

import Session12.b2.entity.Asset;
import Session12.b3.entity.Coffee;
import Session12.b3.entity.Drink;
import Session12.b3.entity.FruitTea;
import Session12.b3.entity.IPromotion;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ArrayList<Drink> drinks = new ArrayList<>();
    public static int choice;
    public static Scanner sc = new Scanner(System.in);
    public static String InEnd = "--------------------------------------------";

    public static void Menu() {
        System.out.println("============== QUẢN LÝ ĐỒ UỐNG ==============");
        System.out.println("1. Thêm món vào Menu");
        System.out.println("2. Hiển thị Menu");
        System.out.println("3. Áp dụng mã giảm giá");
        System.out.println("4. Xóa món");
        System.out.println("5. Thống kê");
        System.out.println("6. Thoát");
        System.out.println("==============================================");
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }

    public static void Task() {
        switch (choice) {
            case 1:
                System.out.println(InEnd);
                System.out.println("THÊM MÓN MỚI:");
                System.out.print("Nhập id: ");
                int id = Integer.parseInt(sc.nextLine());
                System.out.print("Loại nước: [ 1.Cà phê | 2.Trà trái cây ]: ");
                int drinkChoice = Integer.parseInt(sc.nextLine());
                System.out.print("Nhập tên: ");
                String name = sc.nextLine();
                System.out.print("Nhập giá: ");
                double price= Double.parseDouble(sc.nextLine());
                if (drinkChoice == 1) {
                    drinks.add(new Coffee(id,name,price));
                } else {
                    drinks.add(new FruitTea(id,name,price));
                }
                System.out.println("=> Đã thêm món thành công");
                System.out.println(InEnd);
                break;
            case 2:
                System.out.println(InEnd);
                System.out.println("HIỂN THỊ MENU:");
                if (drinks.isEmpty()) {
                    System.out.println("<!> Danh sách trống");
                    System.out.println(InEnd);
                    break;
                }
                int count = 1;
                for (Drink drink : drinks) {
                    System.out.println();
                    System.out.println("Món thứ " + count + ":");
                    count++;
                    drink.showData();
                }
                System.out.println(InEnd);
                break;
            case 3:
                System.out.println(InEnd);
                System.out.println("ÁP DỤNG MÃ GIẢM GIÁ:");
                if (drinks.isEmpty()) {
                    System.out.println("<!> Danh sách trống");
                    System.out.println(InEnd);
                    break;
                }
                System.out.print("Nhập vào tỉ lệ muốn giảm giá chung (%): ");
                Double percentage = Double.parseDouble(sc.nextLine());
                for (Drink drink : drinks) {
                    if (drink instanceof IPromotion) ((IPromotion) drink).applyDiscount(percentage);
                }
                System.out.println("Áp dụng giảm giá toàn bộ món thành công");
                System.out.println(InEnd);
                break;
            case 4:
                System.out.println(InEnd);
                System.out.println("XÓA MÓN:");
                if (drinks.isEmpty()) {
                    System.out.println("<!> Danh sách trống");
                    System.out.println(InEnd);
                    break;
                }
                System.out.print("Nhập vào ID món muốn xóa: ");
                int deleteID = Integer.parseInt(sc.nextLine());
                for  (Drink drink : drinks) {
                    if (drink.getId() == deleteID) {
                        drinks.remove(drink);
                        break;
                    }
                }
                System.out.println("=> Xóa món có ID "+deleteID+" thành công");
                System.out.println(InEnd);
                break;
            case 5:
                System.out.println(InEnd);
                System.out.println("TÍNH GIÁ TIỀN TRUNG BÌNH:");
                if (drinks.isEmpty()) {
                    System.out.println("<!> Danh sách trống");
                    System.out.println(InEnd);
                    break;
                }
                double totalPrice = 0;
                for (Drink drink : drinks) {
                    totalPrice += drink.getPrice();
                }
                System.out.printf("Tổng giá tiền tất cả món hiện tại là: %10.2f VNĐ\n",totalPrice);
                System.out.printf("Giá tiền trung bình là: %10.2f VNĐ\n",totalPrice/drinks.size());
                System.out.println(InEnd);
                break;
            case 6:
                System.out.println(InEnd);
                System.out.println("Tạm biệt !");
                System.out.println(InEnd);
                System.exit(0);
            default:
                System.out.println(InEnd);
                System.out.println("<!> Bạn chỉ được chọn từ 1-6");
                System.out.println(InEnd);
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
