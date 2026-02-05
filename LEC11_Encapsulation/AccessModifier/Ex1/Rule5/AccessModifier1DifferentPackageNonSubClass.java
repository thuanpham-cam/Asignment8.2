
//Rule 5: Different Package Non Sub Class: public được truy cập
//Một file ở trong package Ex 2
package Lec11_Encapsulation.AccessModifier.Ex1.Rule5;

public class AccessModifier1DifferentPackageNonSubClass {

    private int pvt = 1;

    //Thêm Getter
    public int getPvt() {
        return pvt;
    }
    
    int df = 2;


    public int getDf() {
        return df;
    }
    protected int pro = 3;
    
   
    public int getPro(){
        return pro;
    }
    
    public int pbl = 4;

    public void display() {
        System.out.println(pvt);
        System.out.println(df);
        System.out.println(pro);
        System.out.println(pbl);
    }
}
