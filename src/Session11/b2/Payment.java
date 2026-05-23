package Session11.b2;

public abstract class Payment {
    protected double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public abstract void pay();
    public void printAmount(){
        System.out.printf("Hóa đơn thanh toán là %.0f VNĐ\n",amount);
    }
}
