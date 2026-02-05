
package Lec8_ObjectsAndClasses.DefaultConstructor;

public class Student_Age {

    int id;
    String name;
    int age;

    Student_Age(int i, String n) {
        id = i;
        name = n;
    }

    Student_Age(int i, String n, int a) {
        id = i;
        name = n;
        age = a;
    }

    void display() {
        System.out.println(id + " " + name + " " + age);
    }

    public static void main(String[] args) {
        Student_Age s1 = new Student_Age(111, "Thaun");
        Student_Age s2 = new Student_Age(222, "Cam", 25);
        s1.display();
        s2.display();
    }
}
