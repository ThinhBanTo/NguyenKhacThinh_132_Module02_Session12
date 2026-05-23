package Session11.b5.ra.entity;

import java.util.Scanner;

public class Employee {
    //A.thuoc tinh
    private String employeeId;
    private String employeeName;
    private double salary;
    private Role role;

    //B.constructor
    public Employee(String employeeId, String employeeName, double salary) {
        this();
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.salary = salary;
    }

    public Employee() {
    }

    //C.getter/setter

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public double getSalary() {
        if (salary <= 0) salary = 0;
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
    //D.Method:

    /*ĐK:
    employeeId – String: mã nhân viên (bắt đầu bằng E, 5 ký tự, ví dụ: E0001)
    employeeName – String: tên nhân viên (6–30 ký tự)
    role – Enum: {DEV, TESTER, PM, BA}
    salary – double: lương > 0
    */

    /*D.1: InputData:
    -InputID: + (check ID với Exxxx(x-\\d))
              + Lặp liên tục kiểm tra
              + Kiểm tra cótrùng id cũ nào không (exist)
              + để private, trả về kiểu String
    -InputName:
                +Private
                +Lặp liên tục kiểm tra
                +Độ dài 6-30
    -InputRole:
                +Private
                +Lặp liên tục kiêm tra
                +Chọn role
    -InputSalary:
                +Private
                +Lặp liên tục kiểm tra
                +salary>0
     */
    private String inputID(Scanner scanner, Employee[] arrEmp, int index) {
        while (true) {
            System.out.print("Nhập mã nhân viên (Exxxx): ");
            String id = scanner.nextLine();
            if (id.matches("E\\d{4}")) {    //dk 1
                boolean exist = false;    //dk 2
                for (int i = 0; i < index; i++) {
                    if (arrEmp[i].getEmployeeId().equals(id)) {
                        exist = true;
                        break;     //nhập không vi phạm 2 đk mới cho break while
                    }
                }
                if (!exist) return id;
                System.out.println("<!> Mã đã tồn tại !");
            } else System.out.println("<!> Sai định dạng (Exxxx) !");
        }
    }

    private String inputName(Scanner scanner) {
        while (true) {
            System.out.print("Nhập tên nhân viên (6-30 ký tự): ");
            String name = scanner.nextLine();
            if (name.length() >= 6 && name.length() <= 30) {
                return name;
            }
            System.out.println("<!> Tên không hợp lệ, nhập lại !");
        }
    }

    private Role inputRole(Scanner scanner) {
        while (true) {
            System.out.print("Chọn role (DEV/TESTER/PM/BA): ");
            String role = scanner.nextLine();
            if (role.equalsIgnoreCase("DEV")) return Role.DEV;
            else if (role.equalsIgnoreCase("TESTER")) return Role.TESTER;
            else if (role.equalsIgnoreCase("PM")) return Role.PM;
            else if (role.equalsIgnoreCase("BA")) return Role.BA;
            else {
                System.out.println("<!> Nhập sai role, vui lòng thử lại:");
            }
        }
    }

    private double inputSalary(Scanner scanner) {
        while (true) {
            System.out.print("Nhập lương: ");
            double Salary = Double.parseDouble(scanner.nextLine());
            if (Salary > 0) return Salary;
            else System.out.println("<!> Lương phải >0, nhập lại !");
        }
    }

    public void inputData(Scanner scanner, Employee[] arrEmp, int index) {
        this.employeeId = inputID(scanner, arrEmp, index);
        this.employeeName = inputName(scanner);
        this.salary = inputSalary(scanner);
        this.role = inputRole(scanner);
    }

    //D.2: displayData
    public void displayData() {
        System.out.printf("| ID: %s | Tên: %-30s | Vị trí: %-7s | Lương: %10.2f VNĐ |\n",
                employeeId, employeeName, role, salary);
    }
}
