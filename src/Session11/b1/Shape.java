package Session11.b1;

public abstract class Shape {
    protected String name;

    public Shape(String name) {
        this.name = name;
    }

    public abstract double getArea();
    public abstract double getPerimeter();
    public void displayInfo() {
        System.out.println("Tên hình: "+name);
        System.out.printf("Diện tích: %.1f\n",this.getArea());
        System.out.printf("Chu vi: %.1f\n",this.getPerimeter());
    }
}
