package Session11.b3;

import Session11.b2.*;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> employees = new ArrayList<>();
        System.out.println("--- THÊM THÔNG TIN LƯƠNG CÁC NHÂN VIÊN MỚI VÀO DANH SÁCH (Nhập Stop để dừng) ---");
        while(true) {
            System.out.println();
            System.out.print("Loại nhân viên (FullTime/PartTime): ");
            String typeEmployee = sc.nextLine();
            if (typeEmployee.equalsIgnoreCase("Stop")) {
                System.out.println("=> Đã thêm danh sách thành công !");
                break;
            }
            System.out.print("Tên: ");
            String name = sc.nextLine();
            System.out.print("ID: ");
            int id = Integer.parseInt(sc.nextLine());
            if (typeEmployee.equalsIgnoreCase("FullTime"))  {
                System.out.print("Nhập lương cơ bản (VNĐ): ");
                double baseSalary = Double.parseDouble(sc.nextLine());
                employees.add(new FullTimeEmployee(id,name,baseSalary));
            }
            else if (typeEmployee.equalsIgnoreCase("PartTime"))  {
                System.out.print("Số giờ làm việc: ");
                int workHours = Integer.parseInt(sc.nextLine());
                System.out.print("Lương/giờ (VNĐ): ");
                double hourlyRate = Double.parseDouble(sc.nextLine());
                employees.add(new PartTimeEmployee(id,name,workHours,hourlyRate));
            }
        }
        System.out.println("--- HIỂN THỊ DANH SÁCH LƯƠNG NHÂN VIÊN ---");
        for (Employee employee : employees) {
            System.out.println();
            employee.showInfo();
            System.out.printf("Lương nhân viên: %.1f VNĐ\n",employee.calculateSalary());
            //ép kiểu:
            if (employee instanceof BonusEligible) {
                System.out.printf("Số tiền thưởng: %.1f VNĐ\n",((BonusEligible) employee).calculateBonus());
            }
            else System.out.println("Không có thưởng !");
        }
    }
}
