package Session11.b5.ra.entity;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Project {
    //A.thuoc tinh
    private int index;
    private String projectId;
    private String projectName;
    private LocalDate StartDate;
    private LocalDate EndDate;
    private int empInProject = 0;
    private Employee[] employees = new Employee[50];
    private Status status;

    //B.constructor
    public Project() {
    }

    public Project(String projectId, String projectName, LocalDate startDate, LocalDate endDate, Employee[] employees) {
        this();
        this.projectId = projectId;
        this.projectName = projectName;
        StartDate = startDate;
        EndDate = endDate;
        this.employees = employees;
    }
    //C.getter/setter


    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public int getEmpInProject() {
        return empInProject;
    }

    public void setEmpInProject(int empInProject) {
        this.empInProject = empInProject;
    }

    public String getProjectId() {
        return projectId;
    }

    public void setProjectId(String projectId) {
        this.projectId = projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public LocalDate getStartDate() {
        return StartDate;
    }

    public void setStartDate(LocalDate startDate) {
        StartDate = startDate;
    }

    public LocalDate getEndDate() {
        return EndDate;
    }

    public void setEndDate(LocalDate endDate) {
        EndDate = endDate;
    }

    public Employee[] getEmployees() {
        return employees;
    }

    public void setEmployees(Employee[] employees) {
        this.employees = employees;
    }

    //D.Method
    /*ĐK:
    projectId – String: mã dự án (bắt đầu bằng P, 5 ký tự)
    projectName – String: tên dự án (10–50 ký tự, duy nhất)
    startDate – LocalDate: ngày bắt đầu
    endDate – LocalDate: ngày kết thúc (>= startDate)
    employees – mảng Employee: danh sách nhân viên tham gia
    status – Enum: {PLANNING, RUNNING, FINISHED}
     */
    //D.1:
    private String inputID(Scanner scanner, Project[] arrProject, int index) {
        while (true) {
            System.out.print("Nhập mã dự án (Pxxxx): ");
            String id = scanner.nextLine();
            if (id.matches("P\\d{4}")) {
                boolean exist = false;    //dk 2
                for (int i = 0; i < index; i++) {
                    if (arrProject[i].getProjectId().equals(id)) {
                        exist = true;
                        break;
                    }
                }
                if (!exist) return id;
                System.out.println("<!> Mã đã tồn tại !");
            } else System.out.println("<!> Sai định dạng (Pxxxx) !");
        }
    }

    private String inputName(Scanner scanner, Project[] arrProject, int index) {
        while (true) {
            System.out.print("Nhập tên dự án (10-50 ký tự): ");
            String name = scanner.nextLine();
            if (name.length() >= 10 && name.length() <= 50) {
                boolean exist = false;
                for (int i = 0; i < index; i++) {
                    if (arrProject[i].getProjectName().equals(name)) {
                        exist = true;
                        break;
                    }
                }
                if (!exist) return name;
                else System.out.println("<!> Tên đã tồn tại ,vui lòng nhập lại!");
            } else System.out.println("<!> Tên không hợp lệ, nhập lại !");
        }
    }

    private LocalDate inputStartDate(Scanner scanner) {
        //tạo formatter
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        while (true) {
            try {
                System.out.print("Nhập ngày bắt đầu (dd/MM/yyyy): ");
                String startDate = scanner.nextLine();
                return LocalDate.parse(startDate, formatter); // Nếu parse thành công, thoát vòng lặp
            } catch (Exception e) {
                System.out.println("<!> Ngày không hợp lệ! Vui lòng nhập đúng định dạng dd/MM/yyyy:");
            }
        }
    }

    private LocalDate inputEndDate(Scanner scanner, LocalDate startDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        while (true) {
            try {
                System.out.print("Nhập ngày kết thúc (dd/MM/yyyy): ");
                String input = scanner.nextLine();
                LocalDate endDate = LocalDate.parse(input, formatter);

                // Kiểm tra điều kiện logic: endDate >= startDate
                if (!endDate.isBefore(startDate)) {
                    return endDate;
                } else {
                    System.out.println("<!> Ngày kết thúc phải lớn hơn hoặc bằng ngày bắt đầu!");
                }
            } catch (Exception e) {
                System.out.println("<!> Ngày không hợp lệ! Vui lòng nhập đúng định dạng dd/MM/yyyy.");
            }
        }
    }

    //Thêm nhân viên (E1,....) vào dự án P1 --> Xóa (E1,...) ở mảng arrEmp (Employees cả cty) + Thêm (E1,...) vào mảng employees (của dự án)
    public void addEmployeesToProject(Scanner scanner, Employee[] arrEmp, int empIndex) {
        int count;
        while (true) {
            System.out.print("Nhập vào số lượng nhân viên muốn thêm vào dự án: ");
            count = Integer.parseInt(scanner.nextLine());
            if (count > empIndex) System.out.println("<!> Không còn đủ nhân viên để thêm, vui lòng giảm số lượng");
            else break;
        }
        while (count>0){
            System.out.print("Thêm nhân viên có ID: ");
            String id = scanner.nextLine();
            int existEmployee = -1;
            for (int j = 0; j < empIndex; ++j) {
                if (arrEmp[j].getEmployeeId().equals(id)) {
                    count--;
                    existEmployee = j;
                    //thêm
                    employees[empInProject++] = arrEmp[existEmployee];
                }
                if (existEmployee >= 0 && j < empIndex - 1) arrEmp[j] = arrEmp[j + 1];   //xóa
            }
            if (existEmployee >= 0)  empIndex--;
            else System.out.println("<!> Không tìm thấy nhân viên có ID này (Có thể đã nằm trong dự án nào đó hoặc không tồn tại)");
        }
    }
    private Status inputStatus(Scanner scanner) {
        while (true) {
            System.out.print("Chọn status (PLANNING/RUNNING/FINISHED): ");
            String status = scanner.nextLine();
            if (status.equalsIgnoreCase("planning")) return Status.PLANNING;
            else if (status.equalsIgnoreCase("running")) return Status.RUNNING;
            else if (status.equalsIgnoreCase("finished")) return Status.FINISHED;
            else {
                System.out.println("<!> Nhập sai status, vui lòng thử lại:");
            }
        }
    }
    public void inputData(Scanner scanner,Project[] arrProject, int index, Employee[] arrEmp, int empIndex) {
        this.projectId=inputID(scanner,arrProject,index);
        this.projectName=inputName(scanner,arrProject,index);
        this.StartDate=inputStartDate(scanner);
        this.EndDate=inputEndDate(scanner, StartDate);
        this.status=inputStatus(scanner);
    }
    //D.2
    public void displayData() {
        System.out.println("Mã dự án: " + this.projectId);
        System.out.println("Tên dự án: " + this.projectName);
        System.out.println("Thời gian: " + this.StartDate + " đến " + this.EndDate);
        System.out.println("Trạng thái: " + this.status);
        System.out.println("Danh sách nhân viên trong dự án (" + this.empInProject + " người):");
        if (empInProject == 0) {
            System.out.println("<!> Chưa có nhân viên nào");
        } else {
            for (int i = 0; i < empInProject; i++) {
                employees[i].displayData();
            }
        }
    }
    //D.3
    public void countRole() {
        int devCount = 0, testerCount = 0, pmCount = 0, baCount = 0;
        for (int j = 0; j < empInProject; ++j) {
            Role role = employees[j].getRole();
            if (role.equals(Role.DEV)) devCount++;
            else if (role.equals(Role.TESTER)) testerCount++;
            else if (role.equals(Role.PM)) pmCount++;
            else if (role.equals(Role.BA)) baCount++;
        }
        System.out.println("Dự án có:");
        System.out.println("Dev: " + devCount);
        System.out.println("Tester: " + testerCount);
        System.out.println("PM: " + pmCount);
        System.out.println("Ba: " + baCount);
    }
}
