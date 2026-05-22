package Session10.b2;

public class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super();
        this.radius = radius;
    }
    public double area(){
        return Math.PI * radius * radius;
    }
}
