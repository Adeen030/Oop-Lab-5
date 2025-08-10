import java.util.Scanner;
class Address{
    private int stNumber;
    private int hNumber;
    private String city;
    private String code;

    public Address() {
    }

    void setStNumber(int num){
        this.stNumber = num;
    }

    int getStNumber(){
        return this.stNumber;
    }

    void setHNumber(int num){
        this.hNumber = num;
    }

    int getHNumber(){
        return this.hNumber;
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
    private Address a1;

    public Person(Address a1) {
        this.a1 = a1;
    }

    void display(){
        System.out.println("House Number : " + a1.getHNumber());
        System.out.println("Street Number : " + a1.getStNumber());
        System.out.println("City : " + a1.getCity());
        System.out.println("City Code : " + a1.getCode());
    }
}


public class GradedTask1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Address a1 = new Address();

        System.out.println("Enter House Number : ");
        int hNumber = sc.nextInt();
        a1.setHNumber(hNumber);

        System.out.println("Enter Street Number : ");
        int stNumber = sc.nextInt();
        a1.setStNumber(stNumber);

        System.out.println("Enter City : ");
        String city = sc.next();
        a1.setCity(city);

        System.out.println("Enter City Code : ");
        String code = sc.next();
        a1.setCode(code);

        Person p1 = new Person(a1);

        p1.display();
    }    
}
