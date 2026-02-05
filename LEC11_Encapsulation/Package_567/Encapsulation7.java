
package Lec11_Encapsulation.Package_567;

public class Encapsulation7 {

    public static void main(String[] args) {
        Person7 a = new Person7();
        a.name = "Trang";
        a.setWeight(-10);//gọi được setter nhưng khi truyền giá trị âm thì sẽ bị từ chối khi xét điều kiện
        a.setWeight(50); //xét điều kiện hợp lệ nên được gán thành công
        System.out.println("Name: " + a.name);
        System.out.println("Weight: " + a.getWeight()); 
    }
}
