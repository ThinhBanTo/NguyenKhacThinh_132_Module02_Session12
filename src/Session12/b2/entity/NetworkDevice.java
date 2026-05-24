package Session12.b2.entity;

public class NetworkDevice extends Asset {
    //A.
    private int numberOfPorts;
    //B.
    public NetworkDevice(String assetCode, String name, double purchasePrice, int numberOfPorts) {
        super(assetCode, name, purchasePrice);
        this.numberOfPorts = numberOfPorts;
    }
    //D.
    @Override
    public double getMarketValue() {
        return purchasePrice * 0.9; // Khấu hao 10%
    }
}
