package Session10.b5;

import java.util.ArrayList;
import java.util.Scanner;

public class ZooApp {
    public static Scanner input = new Scanner(System.in);
    public static int choice;
    public static ArrayList<Animal> zoo = new  ArrayList<>();
    public static String InEnd = "-----------------------------------------------------";

    public static void Menu() {
        System.out.print("================ ZOO MANAGEMENT MENU ================\n" +
                "1. Tạo đối tượng và hiển thị thông tin (Kế thừa + super)\n" +
                "2. Kiểm tra Overriding: gọi makeSound() của từng con vật\n" +
                "3. Kiểm tra Overloading: gọi eat() và eat(String)\n" +
                "4. Kiểm tra đa hình runtime (Animal array)\n" +
                "5. Gọi phương thức đặc trưng của từng loài\n" +
                "0. Thoát chương trình\n" +
                "======================================================\n" +
                "Lựa chọn của bạn: ");
        choice = Integer.parseInt(input.nextLine());
    }

    public static void Task() {
        if (choice < 0 || choice > 6) {
            System.out.println(InEnd);
            System.out.println("Bạn chỉ được phép chọn từ 0-5, vui lòng thử lại !");
            System.out.println(InEnd);
            return;
        }
        switch (choice) {
            case 0:
                System.out.println(InEnd);
                System.out.println("Tạm biệt !");
                System.out.println(InEnd);
                System.exit(0);
            case 1:
                System.out.println(InEnd);
                System.out.println("--- TẠO THÔNG TIN CHO ĐỘNG VẬT (nhấn Stop để dừng) ---");

                while(true) {
                    System.out.print("AnimalType: ");
                    String animalType = input.nextLine();
                    if (animalType.contains("Stop")) {
                        System.out.println("=> Dừng thành công !");
                        break;
                    }
                    System.out.print("Name: ");
                    String name = input.nextLine();
                    System.out.print("Age: ");
                    int age = Integer.parseInt(input.nextLine());
                    System.out.print("Has fur: ");
                    boolean hasFur = Boolean.parseBoolean(input.nextLine());
                    System.out.println();
                    if (animalType.contains("Dog")) zoo.add(new Dog(name,age,hasFur));
                    else if (animalType.contains("Cat")) zoo.add(new Cat(name,age,hasFur));
                    else if (animalType.contains("Elephant")) zoo.add(new Elephant(name,age,hasFur));
                }
                System.out.println("--- THÔNG TIN CÁC ĐỘNG VẬT ---");
                for (Animal animal : zoo) {
                    animal.showInfo();
                    System.out.println();
                }
                System.out.println(InEnd);
                break;
            case 2:
                System.out.println(InEnd);
                System.out.println("--- OVERRIDING: makeSound() ---");
                for (Animal animal : zoo) {
                    animal.makeSound();
                }
                System.out.println(InEnd);
                break;
            case 3:
                System.out.println(InEnd);
                System.out.println("--- OVERLOADING: eat() ---");
                for (Animal animal : zoo) {
                    animal.eat();
                    System.out.print("Chọn món ăn mới cho nó: ");
                    String food=input.nextLine();
                    animal.eat(food);
                    System.out.println();
                }
                System.out.println(InEnd);
                break;
            case 4:
                System.out.println(InEnd);
                System.out.println("--- POLYMORPHISM RUNTIME ---");
                for (Animal animal : zoo) {
                    animal.makeSound();
                }
                System.out.println(InEnd);
                break;
            case 5:
                System.out.println(InEnd);
                System.out.println("--- PHƯƠNG THỨC RIÊNG ---");
                for (Animal animal : zoo) {
                    //dung instanceof xem nó là class con nào
                    if (animal instanceof Dog) ((Dog) animal).fetchBall();
                    else if (animal instanceof Cat) ((Cat) animal).climbTree();
                    else if (animal instanceof Elephant) ((Elephant) animal).sprayWater();
                }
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
