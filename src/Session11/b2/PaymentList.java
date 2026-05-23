package Session11.b2;

import Session11.b1.Circle;
import Session11.b1.Drawable;
import Session11.b1.Rectangle;
import Session11.b1.Shape;

import java.util.ArrayList;
import java.util.Scanner;

public class PaymentList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Payment> payments = new ArrayList<>();
        System.out.println("--- THÊM CÁC HÓA ĐƠN MỚI VÀO DANH SÁCH (Nhập -1 để dừng) ---");
        while(true) {
            System.out.print("Số tiền hóa đơn: ");
            double amount = Double.parseDouble(sc.nextLine());
            if (amount ==-1) {
                System.out.println("=> Đã thêm danh sách thành công !");
                break;
            }
            System.out.print("Phương thức thanh toán (CashPayment/CreditCardPayment/EwalletPayment) : ");
            String typePayment = sc.nextLine();

            if (typePayment.contains("CashPayment"))  payments.add(new CashPayment(amount));
            else if (typePayment.contains("CreditCardPayment"))  payments.add(new CreditCardPayment(amount));
            else if (typePayment.contains("EWalletPayment"))  payments.add(new EWalletPayment(amount));
            System.out.println();
        }
        System.out.println("--- HIỂN THỊ DANH SÁCH CÁC HÓA ĐƠN ---");
        for (Payment payment : payments) {
            payment.pay();
            payment.printAmount();
            //ép kiểu:
            if (payment instanceof Refundable){
                System.out.print("Bạn có thể hoàn tiền, bạn muốn hoàn tiền không (Yes/No): ");
                String choice= sc.nextLine();
                if (choice.equals("Yes")) ((Refundable) payment).refund();
            }
            System.out.println();
        }
    }
}
