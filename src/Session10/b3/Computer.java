package Session10.b3;

public class Computer {
    private double finalPrice;
    public void calculatePrice(double basePrice) {
        finalPrice = basePrice;
        System.out.printf("Final Price = %.1f\n",finalPrice);
    }
    public void calculatePrice(double basePrice, double tax) {
        finalPrice = basePrice + tax;
        System.out.printf("Final Price = %.1f\n",finalPrice);
    }
    public void calculatePrice(double basePrice, double tax, double discount) {
        finalPrice = basePrice + tax - discount;
        System.out.printf("Final Price = %.1f\n",finalPrice);
    }
}
