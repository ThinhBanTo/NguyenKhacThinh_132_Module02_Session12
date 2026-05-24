package Session12.b2.presentation;

import Session12.b1.entity.Staff;
import Session12.b2.entity.Asset;
import Session12.b2.entity.Computer;
import Session12.b2.entity.NetworkDevice;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ArrayList<Asset> assets = new ArrayList<>();
    public static int choice;
    public static Scanner sc = new Scanner(System.in);
    public static String InEnd = "--------------------------------------------";

    //Khai báo 2 cách findAsset (overload --> khi biên dịch)
    //để static
    public static void findAsset(String assetCode){
        for (Asset asset : assets){
            if (asset.getAssetCode().equals(assetCode)){
                asset.showValue();
                break;
            }
        }
    }
    public static void findAsset(double purchasePrice){
        for (Asset asset : assets){
            if (asset.getPurchasePrice()>purchasePrice){
                asset.showValue();
                break;
            }
        }
    }
    public static void Menu() {
        System.out.println("============== QUẢN LÝ THIẾT BỊ ==============");
        System.out.println("1. Thêm tài sản mới (Máy tính/Thiết bị mạng)");
        System.out.println("2. Xuất báo cáo");
        System.out.println("3. Tìm thiết bị");
        System.out.println("4. Sửa giá mua");
        System.out.println("5. Thoát");
        System.out.println("==============================================");
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }

    public static void Task() {
        switch (choice) {
            case 1:
                System.out.println(InEnd);
                System.out.println("THÊM THIẾT BỊ MỚI:");
                System.out.print("Nhập code: ");
                String assetCode = sc.nextLine();
                System.out.print("Nhập tên: ");
                String name = sc.nextLine();
                System.out.print("Nhập loại thiết bị [1.Máy tính|2.Thiết bị mạng]: ");
                int role = Integer.parseInt(sc.nextLine());
                System.out.print("Nhập mức giá: ");
                double purchasePrice = Double.parseDouble(sc.nextLine());
                if (role == 1) {
                    System.out.print("Nhập số lượng ram: ");
                    int ram = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhập số lượng cpu: ");
                    int cpu = Integer.parseInt(sc.nextLine());
                    assets.add(new Computer(assetCode, name, purchasePrice, ram, cpu));
                } else {
                    System.out.print("Nhập số lượng cổng: ");
                    int NumberOfPosts = Integer.parseInt(sc.nextLine());
                    assets.add(new NetworkDevice(assetCode, name, purchasePrice, NumberOfPosts));
                }
                System.out.println("=> Đã thêm thiết bị thành công");
                System.out.println(InEnd);
                break;
            case 2:
                System.out.println(InEnd);
                System.out.println("BÁO CÁO DANH SÁCH THIẾT BỊ:");
                if (assets.isEmpty()) {
                    System.out.println("<!> Danh sách trống");
                    System.out.println(InEnd);
                    break;
                }
                int countAsset = 1;
                for (Asset asset : assets) {
                    System.out.println("Nhân viên thứ " + countAsset + ":");
                    countAsset++;
                    asset.showValue();
                }
                System.out.println(InEnd);
                break;
            case 3:
                System.out.println(InEnd);
                System.out.println("TÌM KIẾM THIẾT BỊ:");
                if (assets.isEmpty()) {
                    System.out.println("<!> Danh sách trống");
                    System.out.println(InEnd);
                    break;
                }
                System.out.print("Tìm theo [ 1.Mã (code) | 2.Giá thành ]: ");
                int choiceSearch = Integer.parseInt(sc.nextLine());
                if (choiceSearch == 1) {
                    System.out.print("Nhập vào mã cần tìm: ");
                    assetCode=sc.nextLine();
                    System.out.println("Thiết bị có mã (code) "+assetCode+": ");
                    findAsset(assetCode);
                }
                else if (choiceSearch == 2) {
                    System.out.print("Nhập vào giá thành tối thiểu: ");
                    purchasePrice=Double.parseDouble(sc.nextLine());
                    System.out.println("Các thiết bị có giá thành cao hơn mức "+purchasePrice+" VNĐ: ");
                    findAsset(purchasePrice);
                }
                System.out.println(InEnd);
                break;
            case 4:
                System.out.println(InEnd);
                System.out.println("SỬA GIÁ MUA:");
                if (assets.isEmpty()) {
                    System.out.println("<!> Danh sách trống");
                    System.out.println(InEnd);
                    break;
                }
                System.out.print("Mã (code) thiết bị cần sửa: ");
                int updateID = Integer.parseInt(sc.nextLine());
                for (Asset asset : assets) {
                    if (asset.getAssetCode().equals(updateID)) {
                        System.out.print("Sửa lại giá mua: ");
                        asset.setPurchasePrice(Double.parseDouble(sc.nextLine()));
                        break;
                    }
                }
                System.out.println("=> Sửa giá của thiết bị"+updateID+"thành công");
                System.out.println(InEnd);
                break;
            case 5:
                System.out.println(InEnd);
                System.out.println("Tạm biệt !");
                System.out.println(InEnd);
                System.exit(0);
            default:
                System.out.println(InEnd);
                System.out.println("<!> Bạn chỉ được chọn từ 1-5");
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
