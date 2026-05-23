package Session11.b5.ra.presentation;

import Session11.b5.ra.entity.Employee;
import Session11.b5.ra.entity.Project;
import Session11.b5.ra.entity.Status;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class ProjectManagement {
    public static boolean CheckNotEmpty = false;
    public static Project[] projects = new Project[20];
    public static int index = 0;
    public static Scanner sc = new Scanner(System.in);
    public static int choice;
    public static String InEnd = "---------------------------------------------------------";

    public static void MenuProjectManagement() {
        System.out.println("==================== QUẢN DỰ ÁN ====================");
        System.out.println("1. Thêm dự án");
        System.out.println("2. Hiển thị danh sách dự án");
        System.out.println("3. Cập nhật thông tin dự án");
        System.out.println("4. Xóa dự án (chỉ khi chưa có nhân viên tham gia)");
        System.out.println("5. Thêm nhân viên vào dự án");
        System.out.println("6. Tìm kiếm dự án theo tên");
        System.out.println("7. Thống kê số lượng nhân viên theo vai trò trong từng dự án");
        System.out.println("8. Tìm dự án đang chạy và gần kêt thúc nhất");
        System.out.println("9. Thoát");
        System.out.println("====================================================");
        System.out.print("Lựa chọn của bạn: ");
        choice = Integer.parseInt(sc.nextLine());
    }

    public static void TaskProjectManagement() {
        switch (choice) {
            case 1:
                System.out.println(InEnd);
                System.out.println("THÊM DỰ ÁN MỚI:");
                CheckNotEmpty = true;
                System.out.println("Dự án thứ " + (index + 1) + ":");
                Project newProject = new Project();
                newProject.inputData(sc, projects, index, EmployeeManagement.employees, EmployeeManagement.index);
                projects[index++] = newProject;
                System.out.println("=> Đã thêm dự án thành công !");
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
                    System.out.println();
                    projects[i].displayData();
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
                System.out.println("CẬP NHẬT THÔNG TIN DỰ ÁN:");
                int indexFound = -1;
                while (true) {
                    System.out.print("Chọn dự án có ID: ");
                    String idSearch = sc.nextLine();
                    for (int i = 0; i < index; ++i) {
                        if (projects[i].getProjectId().equals(idSearch)) {
                            indexFound = i;
                            break;
                        }
                    }
                    if (indexFound >= 0) break;
                    else System.out.println("<!> Không tồn tại dự án có ID vậy, thử lại ! ");
                }
                projects[indexFound].inputData(sc, projects, index, EmployeeManagement.employees, EmployeeManagement.index);
                System.out.println("=> Đã cập nhật dự án thành công !");
                System.out.println(InEnd);
                break;
            case 4:
                System.out.println(InEnd);
                if (!CheckNotEmpty) {
                    System.out.println("<!> Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                System.out.println("XÓA DỰ ÁN:");

                while (true) {
                    int deleteIndex = -1;
                    boolean doDelete = true;
                    System.out.print("Xóa dự án có ID: ");
                    String deleteID = sc.nextLine();
                    for (int i = 0; i < index; ++i) {
                        if (projects[i].getProjectId().equals(deleteID)) {
                            deleteIndex = i;
                            if (projects[deleteIndex].getEmpInProject() != 0) {
                                System.out.println("<!> Dự án đã có nhân viên");
                                doDelete = false;
                                break;
                            }
                        }
                        if (deleteIndex >= 0 && i < index - 1 && doDelete) projects[i] = projects[i + 1];
                    }
                    if (deleteIndex >= 0) {
                        if (doDelete) {
                            index--;
                            System.out.println("=> Xóa dự án thành công");
                            break;
                        }
                    } else System.out.println("<!> Không tồn tại dự án có ID vậy, thử lại ! ");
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
                System.out.println("THÊM NHÂN VIÊN VÀO DỰ ÁN:");
                while (true) {
                    System.out.print("ID dự án muốn thêm: ");
                    String idSearch = sc.nextLine();
                    boolean check = false;
                    for (int i = 0; i < index; ++i) {
                        if (projects[i].getProjectId().equals(idSearch)) {
                            check = true;
                            projects[i].addEmployeesToProject(sc, EmployeeManagement.employees, EmployeeManagement.index);
                            System.out.println("=> Thêm nhân viên vào dự án thành công");
                            break;
                        }
                    }
                    if (!check) System.out.println("<!> Không tồn tại dự án có ID vậy, thử lại ! ");
                    else break;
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
                System.out.println("TÌM DỰ ÁN THEO TÊN:");
                boolean checkSearch = false;
                while (true) {
                    System.out.print("Nhập vào tên dự án cần tìm kiếm: ");
                    String searchName = sc.nextLine();
                    for (int i = 0; i < index; ++i) {
                        if (projects[i].getProjectName().equalsIgnoreCase(searchName)) {
                            checkSearch = true;
                            projects[i].displayData();
                            break;
                        }
                    }
                    if (!checkSearch) {
                        System.out.println("<!> Không tồn tại dự án có tên như vậy trong danh sách, thử lại: ");
                    } else break;
                }
                System.out.println(InEnd);
                break;
            case 7:
                System.out.println(InEnd);
                if (!CheckNotEmpty) {
                    System.out.println("<!> Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                System.out.println("THỐNG KÊ SỐ LƯỢNG VAI TRÒ TRONG DỰ ÁN:");
                for (int i = 0; i < index; ++i) {
                    System.out.println();
                    System.out.println("Mã dự án: " + projects[i].getProjectId());
                    System.out.println("Tên dự án: " + projects[i].getProjectName());
                    System.out.println("Thời gian: " + projects[i].getStartDate() + " đến " + projects[i].getEndDate());
                    System.out.println("Trạng thái: " + projects[i].getStatus());
                    System.out.println("Danh sách vai trò nhân viên trong dự án (" + projects[i].getEmpInProject() + " người):");
                    if (projects[i].getEmpInProject() == 0) {
                        System.out.println("<!> Chưa có nhân viên nào");
                    } else projects[i].countRole();
                }
                System.out.println(InEnd);
                break;
            case 8:
                System.out.println(InEnd);
                if (!CheckNotEmpty) {
                    System.out.println("<!> Danh sách trống !");
                    System.out.println(InEnd);
                    break;
                }
                System.out.println("TÌM DỰ ÁN ĐANG CHẠY GẦN NHẤT:");
                Project closet= null;
                LocalDate closeEndDate= LocalDate.now();   //khai bao ngay bay gio
                for  (int i = 0; i < index; ++i) {
                    if (projects[i].getStatus().equals(Status.RUNNING)){
                        if (projects[i].getEndDate().isBefore(closeEndDate)){
                            closet = projects[i];
                            closeEndDate= projects[i].getEndDate();
                        }
                    }
                }
                if (closet==null) System.out.println("<!> Không có dự án nào đang chạy");
                else closet.displayData();
                System.out.println(InEnd);
                break;
            case 9:
                break;
            default:
                System.out.println("<!> Bạn chỉ có thể chọn từ 1-9, vui lòng thử lại");
                break;
        }
    }
}
