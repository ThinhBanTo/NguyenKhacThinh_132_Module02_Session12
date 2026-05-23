package Session11.b5.ra.presentation;

import java.util.Scanner;

public class RegularProjectManagement {
    public static String InEnd="---------------------------------------------------------";
    public static int choice;
    public static Scanner sc = new Scanner(System.in);

    public static void menuRegularProject() {
        System.out.println("================== QUẢN LÝ DỰ ÁN CHUNG ==================");
        System.out.println("1. Quản lý nhân viên");
        System.out.println("2. Quản lý dự án");
        System.out.println("3. Thoát");
        System.out.println("=========================================================");
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }

    public static void TaskRegularProject() {
        switch (choice) {
            case 1:
                while (true) {
                    EmployeeManagement.MenuEmployee();
                    EmployeeManagement.TaskEmployee();
                    //nếu chọn 7 để thoát --> break
                    if (EmployeeManagement.choice==7) break;
                }
                break;
            case 2:
                while (true) {
                    ProjectManagement.MenuProjectManagement();
                    ProjectManagement.TaskProjectManagement();
                    if (ProjectManagement.choice==9) break;
                }
                break;
            case 3:
                System.out.println(InEnd);
                System.out.println("Tạm biệt !");
                System.out.println(InEnd);
                System.exit(0);
                break;
            default:
                System.out.println("<!> Bạn chỉ được phép chọn 1-3");
                break;
        }
    }
    public static void main(String[] args) {
        while (true) {
            menuRegularProject();
            TaskRegularProject();
        }
    }
}
