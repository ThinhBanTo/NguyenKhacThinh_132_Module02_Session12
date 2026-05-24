package Session12.b2.entity;

public abstract class Asset {
    //A.
    protected String assetCode;
    protected String name;
    protected double purchasePrice;
    //B.
    public Asset() {
    }

    public Asset(String assetCode, String name, double purchasePrice) {
        this.assetCode = assetCode;
        this.name = name;
        this.purchasePrice = purchasePrice;
    }
    //C.
    public String getAssetCode() {
        return assetCode;
    }

    public void setAssetCode(String assetCode) {
        this.assetCode = assetCode;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }
    //D.
    //D.1: lấy giá
    public abstract double getMarketValue();
    //D.2: show
    public void showValue() {
        System.out.printf("Code: %s | Tên: %s | Giá: %.2f VNĐ\n", assetCode, name, getMarketValue());
    }
}
