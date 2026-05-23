package Session11.b1;

import java.util.ArrayList;
import java.util.Scanner;

public class ShapeArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Shape> shapes = new ArrayList<>();
        System.out.println("--- THÊM CÁC HÌNH MỚI VÀO DANH SÁCH (Stop để dừng) ---");
        while(true) {
            System.out.print("Tên: ");
            String name = input.nextLine();
            if (name.equals("Stop")) {
                System.out.println("=> Đã thêm danh sách thành công !");
                break;
            }
            System.out.print("Loại hình (rectangle/circle): ");
            String typeShape = input.nextLine();
            if (typeShape.equals("rectangle")) {
                System.out.print("Chiều dài: ");
                double height = Double.parseDouble(input.nextLine());
                System.out.print("Chiều rộng: ");
                double width = Double.parseDouble(input.nextLine());
                shapes.add(new Rectangle(name, height, width));
            }
            else if (typeShape.equals("circle")) {
                System.out.print("Bán kính: ");
                double radius = Double.parseDouble(input.nextLine());
                shapes.add(new Circle(name, radius));
            }
            System.out.println();
        }
        System.out.println("--- HIỂN THỊ DANH SÁCH CÁC HÌNH ---");
        for (Shape shape : shapes) {
            shape.displayInfo();
            //ép kiểu cho Shape vào Drawable
            if (shape instanceof Drawable){
                ((Drawable) shape).draw();
            }
            System.out.println();
        }
    }
}
