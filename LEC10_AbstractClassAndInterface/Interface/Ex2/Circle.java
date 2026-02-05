
package LEC10_AbstractClassAndInterface.Interface.Ex2;

public class Circle implements Icolor {

    @Override
    public void drawShape() {
        System.out.println("Drawing a circle");
    }

    @Override
    public void fillColor() {
        System.out.println("Filling the circle with green");
    }
}
