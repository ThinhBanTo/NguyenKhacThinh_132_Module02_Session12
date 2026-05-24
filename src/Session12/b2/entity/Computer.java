package Session12.b2.entity;

public class Computer extends Asset {
    //A.
    private int ram, cpu;
    //B.
    public Computer(String assetCode, String name, double purchasePrice, int ram, int cpu) {
        super(assetCode, name, purchasePrice);
        this.ram = ram;
        this.cpu = cpu;
    }
    //D.
    @Override
    public double getMarketValue() {
        return purchasePrice * 0.8; // Khấu hao 20%
    }
}

