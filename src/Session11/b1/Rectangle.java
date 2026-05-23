package Session11.b1;

public class Rectangle extends Shape implements Drawable {
    private double width;
    private double height;

    public Rectangle(String name, double height, double width) {
        super(name);
        this.height = height;
        this.width = width;
    }

    @Override
    public double getArea(){
        return width * height;
    }
    @Override
    public double getPerimeter(){
        return 2*(width + height);
    }
    @Override
    public void draw() {
        System.out.printf("Đã vẽ hình chữ nhật có kích thước [%.1f và %.1f]\n",height,width);
    }
}
