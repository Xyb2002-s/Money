package Money;

public class CreditCarPaymentimpl implements  Payment {
    public void pay(double money) {
        System.out.println("通过信用卡支付了" + money);
    }
}
