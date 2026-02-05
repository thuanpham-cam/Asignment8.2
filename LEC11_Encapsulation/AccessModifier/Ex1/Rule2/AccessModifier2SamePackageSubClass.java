
package LEC11_Encapsulation.AccessModifier.Ex1.Rule2;

public class AccessModifier2SamePackageSubClass extends AccessModifier1SamePackageSubClass {

    @Override
    public void display() {
        //System.out.println(pvt);
        System.out.println(getPvt()); //truy cập gián tiếp qua getter public
        System.out.println(df);
        System.out.println(pro);
        System.out.println(pbl);
    }
}
