package playmorphism;

import java.awt.*;

public class PolymorphisDemo2 {
    public static void main(String[] args) {
        useAnimal(new Dog());
        useAnimal(new Cat());
        useAnimal(new Pag());

    }
        public static void useAnimal(Animal a) {
            a.eat();
            if (a instanceof Dog) {
                Dog d = (Dog) a;
                d.watchHome();
            }else if (a instanceof Cat) {
                Cat c = (Cat)  a;
                c.watchHome();
            }else if (a instanceof Pag) {
                Pag c = (Pag) a;
            }

    }
}

abstract class Animal {
    public abstract void eat();
}

class Dog extends Animal {

    public void eat() {
        System.out.println("狗吃肉");
    }
    public void watchHome(){
        System.out.println("狗看家...");
    }
}
class Cat extends Animal {

    public void eat() {
        System.out.println("猫吃鱼");
    }
    public void watchHome(){
        System.out.println("猫抓老鼠");
    }
}

class Pag extends Animal {
    public void eat() {
        System.out.println("猪吃料");
    }
}