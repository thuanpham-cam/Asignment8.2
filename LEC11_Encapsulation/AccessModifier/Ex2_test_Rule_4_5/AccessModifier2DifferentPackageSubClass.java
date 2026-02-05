
package Lec11_Encapsulation.AccessModifier.Ex2_test_Rule_4_5;

import Lec11_Encapsulation.AccessModifier.Ex1.Rule4.AccessModifier1DifferentPackageSubClass;

public class AccessModifier2DifferentPackageSubClass extends AccessModifier1DifferentPackageSubClass{

    @Override
    public void display() {
        System.out.println(getPvt());
        System.out.println(getDf());
        System.out.println(pro);
        System.out.println(pbl);
    }

    public static void main(String[] args) {
        AccessModifier1DifferentPackageSubClass obj = new AccessModifier1DifferentPackageSubClass();
        obj.display();
    }
}
