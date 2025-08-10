import java.util.Scanner;
class StudentRecord{
    private String degree;

    public StudentRecord() {
    }

    void setDegree(String degree){
        this.degree = degree;
    }

    String getDegree(){
        return this.degree;
    }
}

class EmployeeRecord{
    private String empId;
    private int empSalary;

    public EmployeeRecord(String empId, int empSalary) {
        this.empId = empId;
        this.empSalary = empSalary;
    }

    String getEmpId(){
        return this.empId;
    }

    int getSalary(){
        return this.empSalary;
    }
}

class Manager{
    private String title;
    private int dues;
    private EmployeeRecord emp;
    private StudentRecord stu;

    public Manager(String title, int dues, EmployeeRecord emp, StudentRecord stu) {
        this.title = title;
        this.dues = dues;
        this.emp = emp;
        this.stu = stu;
    }

    void display(){
        System.out.println("Title : " + this.title);
        System.out.println("Dues : " + this.dues);
        System.out.println("Employee Record is as Follows : ");
        System.out.println("Employee Id : " + emp.getEmpId());
        System.out.println("Employee Salary : " + emp.getSalary());
        System.out.println("Student Record Is as Follows : ");
        System.out.println("Degree : " + stu.getDegree());
    }
}

public class SolvedTask1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StudentRecord s1 = new StudentRecord();

        System.out.println("Enter degree of student : ");
        String degree = sc.next();
        s1.setDegree(degree);

        System.out.println("Enter Employee iD : ");
        String id = sc.next();

        System.out.println("Enter Salary Of Employee : ");
        int salary = sc.nextInt();

        EmployeeRecord emp1 = new EmployeeRecord(id, salary);

        Manager m1 = new Manager("Manager", 15000, emp1, s1);

        m1.display();
    }    
}
