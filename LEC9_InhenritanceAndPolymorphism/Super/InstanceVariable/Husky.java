
package LEC9_InhenritanceAndPolymorphism.Super.InstanceVariable;

public class Husky extends Dog {

    int price = 1500;

    void displayPrice() {
        System.out.println("Dog's price: " + super.price);
        System.out.println("Husly's price: " + price);
    }
}
