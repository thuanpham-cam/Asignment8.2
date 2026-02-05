
package Lec8_ObjectsAndClasses.ThisKeyword;

public class HocSinh {

    int id;
    String name;

    HocSinh(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println(id + " " + name);
    }

    public static void main(String[] args) {
        HocSinh s1 = new HocSinh(111, "Thuan");
        HocSinh s2 = new HocSinh(222, "Cam");
        s1.display();
        s2.display();
    }
}
