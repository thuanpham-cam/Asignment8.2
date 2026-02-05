
package Lec8_ObjectsAndClasses.Example1;

public class Xe {

    private String model;
    private int year;
    
    public Xe(String model, int year) {
        this.model = model;
        this.year = year;
    }

    public void displayDetails() {
        System.out.println("Car Model: " + model + ", Year: " + year);
    }
}
