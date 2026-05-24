package Session12.b3.entity;

public abstract class Drink {
    //A.
    protected int id;
    protected String name;
    protected double price;
    //B.
    public Drink() {
    }

    public Drink(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    //C.

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    //D.
    public abstract void prepare();
    public void showData(){
        System.out.println("Tên món: "+name);
        System.out.print("Cách pha chế: ");
        prepare();
        System.out.printf("Giá: %10.2f VNĐ\n",price);
    }
}
