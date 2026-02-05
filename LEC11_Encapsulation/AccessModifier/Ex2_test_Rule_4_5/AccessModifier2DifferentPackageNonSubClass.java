
package Lec11_Encapsulation.AccessModifier.Ex2_test_Rule_4_5;

import Lec11_Encapsulation.AccessModifier.Ex1.Rule5.AccessModifier1DifferentPackageNonSubClass;

public class AccessModifier2DifferentPackageNonSubClass {

    public static void main(String[] args) {
        AccessModifier1DifferentPackageNonSubClass obj = new AccessModifier1DifferentPackageNonSubClass(); // tạo đối tượng
        System.out.println(obj.getPvt());
        System.out.println(obj.getDf());
        System.out.println(obj.getPro());
        System.out.println(obj.pbl);
    }
}
