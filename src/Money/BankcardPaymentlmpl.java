package Money;

public class BankcardPaymentlmpl implements Payment {
    public void pay(double money) {
        System.out.println("通过银行法网银支付了" + money);
    }
}
