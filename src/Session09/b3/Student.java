package Session09.b3;

import java.util.Scanner;

public class Student {
    //Atributes
    private int id;
    private String name;
    private int age;
    private double gpa;
    //static
    private static int count=0;
    //final
    private final double MIN_GPA=0.0,MAX_GPA=4.0;
    //Constructor
    public Student(int id, String name, int age, double gpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gpa=gpa;
        count++;
    }
    //Methods
    public void printInfo(){
        System.out.println("ID: "+id);
        System.out.println("Tên: "+name);
        System.out.println("Tuổi: "+age);
        System.out.println("GPA: "+gpa);
    }
    public static int getCount(){
        return count;
    }
}
