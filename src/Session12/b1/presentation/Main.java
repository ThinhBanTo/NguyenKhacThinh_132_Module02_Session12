package Session12.b1.presentation;

import Session12.b1.entity.AdminStaff;
import Session12.b1.entity.Lecturer;
import Session12.b1.entity.Staff;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static ArrayList<Staff> staffs = new ArrayList<>();
    public static int choice;
    public static Scanner sc = new Scanner(System.in);
    public static String InEnd = "--------------------------------------------";

    public static void Menu() {
        System.out.println("============== QUẢN LÝ NHÂN VIÊN ==============");
        System.out.println("1. Thêm nhân viên mới (Giảng viên/Nhân viên)");
        System.out.println("2. Hiển thị danh sách nhân viên");
        System.out.println("3. Cập nhật thông tin nhân viên");
        System.out.println("4. Xóa nhân viên");
        System.out.println("5. Thoát");
        System.out.println("===============================================");
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }

    public static void Task() {
        switch (choice) {
            case 1:
                System.out.println(InEnd);
                System.out.println("THÊM NHÂN VIÊN MỚI:");
                System.out.print("Nhập ID: ");
                int id = Integer.parseInt(sc.nextLine());
                System.out.print("Nhập tên: ");
                String name = sc.nextLine();
                System.out.print("Chọn role [1.Giảng viên|2.Nhân viên]: ");
                int role = Integer.parseInt(sc.nextLine());
                System.out.print("Nhập mức lương: ");
                double baseSalary = Double.parseDouble(sc.nextLine());
                if (role == 1) {
                    System.out.print("Nhập số giờ giảng dạy: ");
                    int teachingHours = Integer.parseInt(sc.nextLine());
                    staffs.add(new Lecturer(id, name, baseSalary, teachingHours));
                } else {
                    System.out.print("Nhập vào lương thưởng: ");
                    double bonus = Double.parseDouble(sc.nextLine());
                    staffs.add(new AdminStaff(id, name, baseSalary, bonus));
                }
                System.out.println("=> Đã thêm nhân viên thành công");
                System.out.println(InEnd);
                break;
            case 2:
                System.out.println(InEnd);
                System.out.println("DANH SÁCH NHÂN VIÊN:");
                if (staffs.isEmpty()) {
                    System.out.println("<!> Danh sách trống");
                    System.out.println(InEnd);
                    break;
                }
                int countStaff = 1;
                for (Staff staff : staffs) {
                    System.out.println("Nhân viên thứ " + countStaff + ":");
                    countStaff++;
                    System.out.printf("ID: %d|Họ tên: %-20s|Lương/tháng: %-10.2f VNĐ\n", staff.getId(), staff.getName(), staff.getBaseSalary());
                }
                System.out.println(InEnd);
                break;
            case 3:
                System.out.println(InEnd);
                System.out.println("CẬP NHẬT THÔNG TIN NHÂN VIÊN:");
                if (staffs.isEmpty()) {
                    System.out.println("<!> Danh sách trống");
                    System.out.println(InEnd);
                    break;
                }
                System.out.print("ID nhân viên cần sửa: ");
                int updateID = Integer.parseInt(sc.nextLine());
                for (Staff staff : staffs) {
                    if (staff.getId() == updateID) {
                        System.out.print("Nhập tên: ");
                        staff.setName(sc.nextLine());
                        System.out.print("Nhập mức lương: ");
                        staff.setBaseSalary(Double.parseDouble(sc.nextLine()));
                        if (staff instanceof Lecturer) {
                            System.out.print("Nhập số giờ giảng dạy: ");
                            ((Lecturer) staff).setTeachingHours(Integer.parseInt(sc.nextLine()));
                        } else if (staff instanceof AdminStaff) {
                            System.out.print("Nhập vào lương thưởng: ");
                            ((AdminStaff) staff).setBonus(Double.parseDouble(sc.nextLine()));
                        }
                        break;
                    }
                }
                System.out.println("=> Sửa thông tin nhân viên thành công");
                System.out.println(InEnd);
                break;
            case 4:
                System.out.println(InEnd);
                System.out.println("XÓA NHÂN VIÊN:");
                if (staffs.isEmpty()) {
                    System.out.println("<!> Danh sách trống");
                    System.out.println(InEnd);
                    break;
                }
                System.out.print("ID nhân viên cần xóa: ");
                int deleteID = Integer.parseInt(sc.nextLine());
                for (Staff staff : staffs) {
                    if (staff.getId() == deleteID) {
                        staffs.remove(staff);
                        break;
                    }
                }
                System.out.println("=> Xóa nhân viên thành công");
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
