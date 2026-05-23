package Session11.b5.ra.presentation;

import Session11.b5.ra.entity.Employee;

import java.util.Arrays;
import java.util.Scanner;

public class EmployeeManagement {
    public static boolean CheckNotEmpty = false;
    public static Employee[] employees = new Employee[1000];
    public static int index = 0;
    public static Scanner sc = new Scanner(System.in);
    public static int choice;
    public static String InEnd = "---------------------------------------------------------";

    public static void MenuEmployee() {
        System.out.println("==================== QUẢN LÝ NHÂN VIÊN ====================");
        System.out.println("1. Thêm nhân viên");
        System.out.println("2. Hiển thị danh sách nhân viên");
        System.out.println("3. Cập nhật thông tin nhân viên");
        System.out.println("4. Xóa nhân viên");
        System.out.println("5. Tìm kiếm nhân viên theo tên");
        System.out.println("6. Sắp xếp nhân viên theo lương giảm dần");
        System.out.println("7. Thoát");
        System.out.println("==========================================================");
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }

    public static void TaskEmployee() {
        switch (choice) {
            case 1:
                System.out.println(InEnd);
                System.out.println("THÊM NHÂN VIÊN MỚI:");
                CheckNotEmpty = true;
                System.out.println("Nhân viên thứ " + (index + 1) + ":");
                Employee newEmployee = new Employee();
                newEmployee.inputData(sc, employees, index);
                employees[index++] = newEmployee;
                System.out.println("=> Đã thêm nhân viên thành công !");
                System.out.println(InEnd);
                break;
            case 2:
                System.out.println(InEnd);
                if (!CheckNotEmpty) {
                    System.out.println("<!> Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                System.out.println("HIỂN THỊ DANH SÁCH:");
                for (int i = 0; i < index; i++) {
                    employees[i].displayData();
                }
                System.out.println(InEnd);
                break;
            case 3:
                System.out.println(InEnd);
                if (!CheckNotEmpty) {
                    System.out.println("<!> Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                System.out.println("CẬP NHẬT THÔNG TIN NHÂN VIÊN:");
                int indexFound = -1;
                while (true) {
                    System.out.print("Chọn nhân viên có ID: ");
                    String idSearch = sc.nextLine();
                    for (int i = 0; i < index; ++i) {
                        if (employees[i].getEmployeeId().equals(idSearch)) {
                            indexFound = i;
                            break;
                        }
                    }
                    if (indexFound >= 0) break;
                    else System.out.println("<!> Không tồn tại nhân viên có ID vậy, thử lại ! ");
                }
                System.out.print("Sửa tên mới (Stop để bỏ qua): ");
                String newName = sc.nextLine();
                if (!newName.equalsIgnoreCase("stop")) employees[indexFound].setEmployeeName(newName);
                System.out.print("Sửa lương mới (-1 để bỏ qua): ");
                double newSalary = Double.parseDouble(sc.nextLine());
                if (newSalary > 0) employees[indexFound].setSalary(newSalary);
                System.out.println("=> Đã cập nhật nhân viên thành công !");
                System.out.println(InEnd);
                break;
            case 4:
                System.out.println(InEnd);
                if (!CheckNotEmpty) {
                    System.out.println("<!> Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                System.out.println("XÓA NHÂN VIÊN:");
                int deleteIndex = -1;
                while (true) {
                    System.out.print("Xóa nhân viên có ID: ");
                    String deleteID = sc.nextLine();
                    for (int i = 0; i < index; ++i) {
                        if (employees[i].getEmployeeId().equals(deleteID)) {
                            deleteIndex = i;
                        }
                        if (deleteIndex >= 0 && i < index - 1) employees[i] = employees[i + 1];
                    }
                    if (deleteIndex >= 0) {
                        index--;
                        break;
                    } else System.out.println("<!> Không tồn tại nhân viên có ID vậy, thử lại ! ");
                }
                if (index == 0) CheckNotEmpty = false;
                System.out.println(InEnd);
                break;
            case 5:
                System.out.println(InEnd);
                if (!CheckNotEmpty) {
                    System.out.println("<!> Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                System.out.println("TÌM KIẾM NHÂN VIÊN (THEO TÊN):");
                boolean checkSearch = false;
                while (true) {
                    System.out.print("Nhập vào tên nhân viên cần tìm kiếm: ");
                    String searchName = sc.nextLine();
                    for (int i = 0; i < index; ++i) {
                        if (employees[i].getEmployeeName().equalsIgnoreCase(searchName)) {
                            checkSearch = true;
                            employees[i].displayData();
                            break;
                        }
                    }
                    if (!checkSearch) {
                        System.out.println("<!> Không tồn tại nhân viên có tên như vậy trong danh sách, thử lại: ");
                    } else break;
                }
                System.out.println(InEnd);
                break;
            case 6:
                System.out.println(InEnd);
                if (!CheckNotEmpty) {
                    System.out.println("<!> Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                //bubble sort
                for (int i = 0; i < index; ++i) {
                    for (int j = i + 1; j < index; ++j) {
                        if (employees[i].getSalary() < employees[j].getSalary()) {
                            Employee tempEmployee = employees[i];
                            employees[i] = employees[j];
                            employees[j] = tempEmployee;
                        }
                    }
                }
                System.out.println("=> Đã sắp xếp thành công !");
                System.out.println(InEnd);
                break;
            case 7:
                break;
            default:
                System.out.println("<!> Bạn chỉ có thể chọn từ 1-7, vui lòng thử lại");
                break;
        }
    }
}
