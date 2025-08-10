import java.util.Scanner;
class Pizza{
    private String size;
    private int cheeseToppings;
    private int pepperoniToppings;
    private int hamToppings;

    public Pizza(String size, int cheeseToppings, int pepperoniToppings, int hamToppings) {
        this.size = size;
        this.cheeseToppings = cheeseToppings;
        this.pepperoniToppings = pepperoniToppings;
        this.hamToppings = hamToppings;
    }

    void setSize(String size){
        this.size = size;
    }

    String getSize(){
        return this.size;
    }

    void setCheeseToppings(int num){
        this.cheeseToppings = num;
    }

    int getCheeseToppings(){
        return this.cheeseToppings;
    }

    void setPepperoniToppings(int num){
        this.pepperoniToppings = num;
    }

    int getPepperoniToppings(){
        return this.pepperoniToppings;
    }

    void setHamToppings(int num){
        this.hamToppings = num;
    }

    int getHamToppings(){
        return this.hamToppings;
    }

    double calcCost(){
        double total = 0;
        if(this.size.equalsIgnoreCase("small")){
            total = 10 + (2 * this.cheeseToppings + 2 * this.pepperoniToppings + 2 * this.hamToppings);
        }
        else if(this.size.equalsIgnoreCase("Medium")){
            total = 12 + (2 * this.cheeseToppings + 2 * this.pepperoniToppings + 2 * this.hamToppings);
        }
        else{
            total = 14 + (2 * this.cheeseToppings + 2 * this.pepperoniToppings + 2 * this.hamToppings);
        }
        return total;
    }

    void display(){
        System.out.println("Pizza Size : " + this.size);
        System.out.println("Cheese Toppings : " + this.cheeseToppings);
        System.out.println("Pepperoni Toppings : " + this.pepperoniToppings);
        System.out.println("Ham Toppings : " + this.hamToppings);
    }
}

class PizzaOrder{
    private Pizza p1;
    private Pizza p2;
    private Pizza p3;

    public PizzaOrder(Pizza p1, Pizza p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    

    public PizzaOrder(Pizza p1, Pizza p2, Pizza p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }

    double calcTotal(){
        if(p3 == null){
        return p1.calcCost() + p2.calcCost();
        }
        else{
        return p1.calcCost() + p2.calcCost() + p3.calcCost();
        }
    }
    
}

public class GradedTask4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the pizza : ");
        String size = sc.next();

        System.out.println("Enter the amount of cheese Toppings : ");
        int chTopping = sc.nextInt();

        System.out.println("Enter the amount of pepperoni Toppings : ");
        int pepTopping = sc.nextInt();

        System.out.println("Enter the amount of ham Toppings : ");
        int hamTopping = sc.nextInt();

        Pizza p1 = new Pizza(size, chTopping, pepTopping, hamTopping);

        p1.display();
        System.out.println("The cost of pizza 1 is : " + p1.calcCost());

        System.out.println("Enter the size of the pizza 2 : ");
        size = sc.next();

        System.out.println("Enter the amount of cheese Toppings on Pizza 2 : ");
        chTopping = sc.nextInt();

        System.out.println("Enter the amount of pepperoni Toppings on Pizza 2 : ");
        pepTopping = sc.nextInt();

        System.out.println("Enter the amount of ham Toppings on Pizza 2 : ");
        hamTopping = sc.nextInt();

        Pizza p2 = new Pizza(size, chTopping, pepTopping, hamTopping);

        p2.display();
        System.out.println("The cost of pizza 2 is : " + p2.calcCost());

        PizzaOrder o1 = new PizzaOrder(p1, p2);
        System.out.println("The total Cost Of Order is : " + o1.calcTotal());
    }
}
