package LEC11_Encapsulation.AccessModifier.Ex1.Rule1;

//Rule 1: Same class: default, private, protected, public đều truy cập được
public class AccessModifier {

    private int pvt = 1;
    int df = 2; //default không phải là từ khoá
    protected int pro = 3;
    public int pbl = 4;

    public void display() {
        System.out.println(pvt);//có thể truy cập
        System.out.println(df);//có thể truy cập 
        System.out.println(pro);//có thể truy cập 
        System.out.println(pbl);//có thể truy cập 
    }

    //dùng hàm main để chạy ctrình
    public static void main(String[] args) {
        AccessModifier obj = new AccessModifier();
        obj.display(); // gọi hàm
    }
}
