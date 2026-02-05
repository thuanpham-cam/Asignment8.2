
package LEC11_Encapsulation.StaticMethod;

public class Student{

    int rollno;
    String name;
    static String college = "DTU";

    static void change() {
        college = "BBDIT";
    }

    Student(int r, String n) {
        rollno = r;
        name = n;
    }

    void display() {
        System.out.println(rollno + " " + name + " " + college);
    }

    public static void main(String[] args) {
        Student.change(); //gọi hàm change

        Student s1 = new Student(111, "Thuan");
        Student s2 = new Student(222, "cam");

        s1.display();
        s2.display();
    }
}
