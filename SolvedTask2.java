import java.util.Scanner;
class Date{
    private int day;
    private int month;
    private int year;

    public Date(int day, int month, int year) {
        this.day = checkDay(day);
        this.month = checkMonth(month);
        this.year = year;
    }

    int checkDay(int day){
       int monthDays [] = {31, 28, 31, 30,31, 30, 31, 31, 30, 31, 30, 31};
       if(day > 0 && day <= monthDays[month]){
        return day;
       }
       else if((day == 29 && this.month == 2) && (this.year % 400 == 0 || this.year % 4 == 0 && this.year % 100 != 0)){
        return  day;
       }
       else{
        System.out.println("Invalid date ");
       }
       return 1;
    }

    int checkMonth(int month){
        if(month > 0 && month <= 12){
            return month;
        }
        else{
            System.out.println("Invalid Month Entry : ");
            return 1;
        }
    }

    void display(){
        System.out.println(this.month + " - " + this.day + " - " + this.year);
    }
}

class Employee{
    private String name;
    private String fName;
    private Date birthDate;
    private Date hireDate;

    public Employee(String name, String fName, Date birthDate, Date hireDate) {
        this.name = name;
        this.fName = fName;
        this.birthDate = birthDate;
        this.hireDate = hireDate;
    }

    void display(){
        System.out.println("Name : " + this.name + " Fathers Name : " + this.fName);

        birthDate.display();

        hireDate.display();
    }
}

public class SolvedTask2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter day Of Birth : ");
        int day = sc.nextInt();

        System.out.println("Enter Month of Birth : ");
        int month = sc.nextInt();

        System.out.println("Enter year of Birth : ");
        int year = sc.nextInt();

        Date bday = new Date(day, month, year);
        
        System.out.println("Enter day of Hiring : ");
        day = sc.nextInt();

        System.out.println("Enter Month Of Hiring : ");
        month = sc.nextInt();

        System.out.println("Enter Year Of Hiring : ");
        year = sc.nextInt();

        Date hireDate = new Date(day, month, year);


        System.out.println("Enter Name Of Employee : ");
        String name = sc.next();

        System.out.println("Enter Fathers Name : ");
        String fname = sc.next();

        Employee e1 = new Employee(name, fname, bday, hireDate);
        e1.display();

    }    
}
