
package Lec11_Encapsulation.Package_567;

public class EncapsulationExits5 { // được tách ra từ code cũ trang 5

    public static void main(String[] args) {
        Person5 a = new Person5();
        a.name = "Trang";
        a.weight = -10;
        //Có thể gán vì weight là public
        //Sai nguyên tắc Encapsulation (không kiểm soát dữ liệu)
    }
}
