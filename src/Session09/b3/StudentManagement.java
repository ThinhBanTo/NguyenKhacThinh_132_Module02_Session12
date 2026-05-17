package Session09.b3;

import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        System.out.println("Danh sách sinh viên:");
        Student s1 = new Student(1, "Nguyen Khac Thinh 1", 20, 4.0);
        Student s2 = new Student(2, "Nguyen Khac Thinh 2", 20, 3.0);
        Student s3 = new Student(3, "Nguyen Khac Thinh 3", 20, 2.0);
        s1.printInfo();
        s2.printInfo();
        s3.printInfo();
        System.out.println("Tổng số sinh viên là: " + Student.getCount());
    }
}
