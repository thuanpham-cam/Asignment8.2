
package Lec8_ObjectsAndClasses.Example4;

public class OverLoadingEx3 {

    public static void printlnInfor(String name, int age) {
        System.out.println("Ten: " + name + ", Tuoi: " + age);
    }

    public static void printlnInfor(int age, String name) {
        System.out.println("Tuoi: " + age + ", Ten: " + name);
    }
}
