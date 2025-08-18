package pojo;

public class Student {
    private String name;
    private int age;

    public Student() {

    }

    @Override
    public boolean equals(Object obj) {
        Student stu = (Student) obj;
        return this.age == stu.age && this.name.equals(stu.name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String toString() {
        return "Student [name=" + name + ", age=" + age + "]";
    }

}
