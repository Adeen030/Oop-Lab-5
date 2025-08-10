import java.util.Scanner;
class Address{
    private String city;
    private String code;

    public Address() {
    }

    void setCity(String name){
        this.city = name;
    }

    String getCity(){
        return this.city;
    }

    void setCode(String code){
        this.code = code;
    }

    String getCode(){
        return this.code;
    }
}

class Person{
    private String name;
    private Address a1;

    public Person(Address a1, String name) {
        this.name = name;
        this.a1 = a1;
    }

    void display(){
        System.out.println("Name : " + this.name);
        System.out.println("City : " + a1.getCity());
        System.out.println("City Code : " + a1.getCode());
    }
}

class Book{
    private String bookName;
    private String publisher;
    private Person author;

    public Book(String bookName, String publisher, Person author) {
        this.bookName = bookName;
        this.publisher = publisher;
        this.author = author;
    }

    void display(){
        
        System.out.println("Book Name : " + this.bookName);

        System.out.println("Publisher : " + this.publisher);

        System.out.println("Author's Information : ");
        author.display();
    }

}

public class GradedTask2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Address a1 = new Address();

        System.out.println("Enter City : ");
        String city = sc.next();
        a1.setCity(city);

        System.out.println("Enter City Code : ");
        String code = sc.next();
        a1.setCode(code);

        System.out.println("Enter name of the Author : ");
        String name = sc.next();
        Person author = new Person(a1, name);


        System.out.println("Enter Book Name : ");
        String bookName = sc.next();
        System.out.println("Enter The Name Of The Publisher : ");
        String publisher = sc.next();
        Book b1 = new Book(bookName, publisher, author);
        b1.display();
    }    
}
