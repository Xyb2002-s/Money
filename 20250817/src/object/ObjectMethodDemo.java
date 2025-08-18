package object;

import pojo.Student;

public class ObjectMethodDemo {
    /*
    == 号
    1、基本数据类型：比较数据值
    2、引用数据类型：比较地址值
    object中equals的方法为
    public boolean equals(Object obj) {
        return (this == obj);
    }
    重写equals方法
     */
    public static void main(String[] args) {
        Student stu1 = new Student("张三",25);
        Student stu2 = new Student("张三",24);

        System.out.println(stu1==stu2);
        System.out.println(stu1.equals(stu2));
    }
}
