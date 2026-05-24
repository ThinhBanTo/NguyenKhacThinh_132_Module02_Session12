package Session12.b3.entity;

public class Coffee extends Drink implements IPromotion {

    public Coffee(int id, String name, double price) {
        super(id, name, price);
    }
    @Override
    public void prepare() {
        System.out.println("Pha bằng máy");
    }
    @Override
    public void applyDiscount(double percentage) {
        this.price = price*(100-percentage)/100;
    }
}
