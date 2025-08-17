package playmorphism;

public class PolymorphismDemo1 {
    /*
    多态的前提：
    1、继承  | 实现关系
    2、方法重写
    3、父类引用指向子类对线


     多态的成员访问特点：
     */
    public static void main(String[] args) {
    // 子类引用子类
        Zi z = new Zi();
        System.out.println(z.num);
        z.show();
        // 父类引用 指向子类
        Fu f = new Zi();
        System.out.println(f.num);
        f.show();

    }
}

class Fu {
    int num = 10 ;

    public void show() {
        System.out.println("FU...show...");
    }

}

class Zi extends Fu {
    int num = 20 ;

    @Override
    public void show() {
        System.out.println("ZI...show...");
    }
}
