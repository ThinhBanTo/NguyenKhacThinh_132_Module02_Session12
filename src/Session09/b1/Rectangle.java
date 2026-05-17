package Session09.b1;

public class Rectangle {

    //1. atribute
    private double width;
    private double height;
    //2.constructor
    Rectangle(double width,double height) {
        this.width = width;
        this.height = height;
    }
    //3.methods
    public double getArea() {
        return width * height;
    }
    public double getPerimeter() {
        return 2*(width + height);
    }
    public void print() {
        System.out.println("Rectangle: [width="+width+", height="+height+", area="+getArea()+", perimeter="+getPerimeter()+"]");
    }
}
