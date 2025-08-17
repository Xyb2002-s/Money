package Money;

import java.util.Scanner;

public class TestMoney {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输出您选择支付的银行为： 1.支付宝支付   2.网银支付   3信用卡支付");

        Payment payment = null ;

    switch (sc.nextInt()) {
        case 1:
            payment = new BankcardPaymentlmpl();
            break;
        case 2:
            payment = new PlatfromPaymentmpl();
            break;
        case 3:
            payment = new BankcardPaymentlmpl();
            break;
    }
    System.out.println("请输入您支付的金额为");
    double money = sc.nextDouble();
    payment.pay(money);
    }
}
