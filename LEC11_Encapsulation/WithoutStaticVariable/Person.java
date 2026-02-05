
package LEC11_Encapsulation.WithoutStaticVariable;

public class Person {

    private String name;
    private int count = 0; 

    public Person(String n) {
        name = n;
        count++;
        System.out.println(count);
    }

    public static void main(String[] args) {
        Person p1 = new Person("Thuan");//count = 0 => count++ => in 1
        Person p2 = new Person("Cam"); //count = 0 => count++ => in 1
        Person p3 = new Person("Kkk"); //count = => count++ => in 1

    }
}
// in ra 1 1 1 
