
package Lec9_InhenritanceAndPolymorphism.Aggregation;

public class Processor {

    public static void main(String[] args) {
        Author author = new Author("101", "abc ");
        Sach book = new Sach("1", "Nha gia kim", author);
        System.out.println("Book information: " + book);
    }

}
