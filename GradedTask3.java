import java.util.Scanner;
class Point{
    private double  x;
    private double  y;

    public Point() {
    }

    void setX(double x){
        this.x = x;
    }

    double getX(){
        return this.x;
    }

    void setY(double y){
        this.y = y;
    }

    double getY(){
        return this.y;
    }

    void display(){
        System.out.println("X coordinate : " + this.x);
        System.out.println("Y coordinate : " + this.y);
    }
}


class Line{
    private Point startPoint;
    private Point endPoint;

    public Line() {
    }

    public Line(Point startPoint, Point endPoint) {
        this.startPoint = startPoint;
        this.endPoint = endPoint;
    }

    void calcLength(){
        double l = Math.sqrt((Math.pow(startPoint.getX() - endPoint.getX(),2)) + (Math.pow(startPoint.getY() - endPoint.getY(),2)));
        System.out.println("Length of line is : " + l);
    }
}


public class GradedTask3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Point startPoint = new Point();

        System.out.println("Enter Start Point X : ");
        double x2 = sc.nextDouble();
        startPoint.setX(x2);

        System.out.println("Enter Start Point Y : ");
        double y2 = sc.nextDouble();
        startPoint.setY(y2);    

        Point endPoint = new Point();

        System.out.println("Enter end Point X : ");
        double x1 = sc.nextDouble();
        endPoint.setX(x1);

        System.out.println("Enter end Point Y : ");
        double y1 = sc.nextDouble();
        endPoint.setY(y1);

        Line l1 = new Line(startPoint, endPoint);

        l1.calcLength();

        System.out.println("For Line 2 : ");

        Point startPoint2 = new Point();

        System.out.println("Enter start Point X : ");
        x2=sc.nextDouble();
        startPoint2.setX(x2);

        System.out.println("Enter start Point Y : ");
        y2 = sc.nextDouble();
        startPoint2.setY(y2);

        Point endPoint2 = new Point();

        System.out.println("Enter end Point X : ");
        x1 = sc.nextDouble();
        endPoint2.setX(x1);

        System.out.println("Enter end Point Y : ");
        y1 = sc.nextDouble();
        endPoint2.setY(y1);

        Line l2 = new Line(startPoint2, endPoint2);
        l2.calcLength();
    } 
}
