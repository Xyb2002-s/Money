package Money;

public class PlatfromPaymentmpl implements Payment {
    public void pay(double money) {
        System.out.println("通过支付平台支付" + money);
    }
}
