package order;


import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("请输入：1.国内订单  2.国外订单");
    int choice = sc.nextInt();
    OrderService orderService = null;
    switch (choice) {
        case 1:
            //创建国内订单业务类
            orderService = new OrderServiceimpl();
            break;
        case 2:
            //创建国外订单业务累
            orderService = new OverseasServiceimpl();
            ((OverseasServiceimpl) orderService).check();
            break;

    }
        orderService.create();
        orderService.findOne();
        orderService.findList();
        orderService.cancel();
        orderService.finish();
        orderService.paid();



    }
}
