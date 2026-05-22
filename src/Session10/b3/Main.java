package Session10.b3;

public class Main
{
    public static void main(String[] args)
    {
        Computer c1= new Computer();
        System.out.println("[Using basePrice only]");
        c1.calculatePrice(1000);
        System.out.println("[Using basePrice + tax]");
        c1.calculatePrice(1000,100);
        System.out.println("[Using basePrice + tax +discount]");
        c1.calculatePrice(1000,100,50);
    }
}
