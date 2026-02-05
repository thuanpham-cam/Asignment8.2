
package LEC8_ObjectsAndClasses.Example_OverLoadingWithTypePromotion;

public class PromotionEx { 

    public void display(int a) {
        System.out.println("Integer: " + a);
    }

    public void display(double a) {
        System.out.println("Double: " + a);
    }

    public static void main(String[] args) {
        PromotionEx obj = new PromotionEx();
        obj.display(5);//Int
        obj.display(5.0);//Double
        obj.display(5L);//double
    }
}
