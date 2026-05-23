package Session11.b2;

public class EWalletPayment extends Payment implements Refundable{
    public EWalletPayment(double amount) {
        super(amount);
    }
    @Override
    public void pay() {
        System.out.println("Thanh toán bằng ví EWallet:");
    }
    @Override
    public void refund() {
        System.out.println("Hoàn tiền vào ví EWallet");
    }
}
