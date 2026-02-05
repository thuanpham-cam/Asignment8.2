
package LEC9_InhenritanceAndPolymorphism.RunTime_Polymorphism;

public class Processor {

    public static void main(String[] args) {
        Animal animal = new Animal();
        animal.makeSound();

        Cat cat = new Cat();
        cat.makeSound();

        Dog dog = new Dog();
        dog.makeSound();
    }
}
