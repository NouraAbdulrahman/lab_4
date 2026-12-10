import java.util.Scanner;

public class TestShape {
    public static void main(String[] args){

        Scanner input=new Scanner(System.in);
        System.out.println("Enter circle radius");
        double radius=input.nextDouble();
        Circle circle=new Circle(radius);
        System.out.printf("Circle Radius:%.2f,Area:%.2f,Circumference:%2f",circle.getRadius(),circle.calculateArea(),circle.CalculateCircumference());
        System.out.println();
        System.out.println("Enter rectangle height:");
        double recHeight=input.nextDouble();
        System.out.println("Enter rectangle width:");
        double rectWidth=input.nextDouble();
        Rectangle rectangle=new Rectangle(recHeight,rectWidth);
        System.out.printf(" Rectangle Height:%.2f,width:%2f,Area:%.2f,perimeter:%2f",rectangle.getHigh(),rectangle.getWidth(),rectangle.calculateArea(),rectangle.CalculateCircumference());
        System.out.println();
System.out.println("Enter triangle height:");
double triHeight=input.nextDouble();
    System.out.println("enter triangle base");
    double triBase=input.nextDouble();
    Triangle triangle=new Triangle(triHeight,triBase);
    System.out.printf(" Triangle Height:%.2f,Base:%2f,Area:%.2f,perimeter:%2f",triangle.getHeight(),triangle.getBase(),triangle.calculateArea(),triangle.CalculateCircumference());
        System.out.println();
    }
}
