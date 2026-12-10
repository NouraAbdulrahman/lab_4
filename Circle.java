public class Circle extends Shape{
private double Radius;
public Circle(double radius){
    super();
    this.Radius=radius;
}

    public Circle(double radius,int x,int y) {
        super(x,y);
        Radius = radius;
    }

    public double getRadius() {
        return Radius;
    }

    public void setRadius(double radius) {
        Radius = radius;
    }

    @Override
    public double calculateArea() {
        return 3.14*Radius*Radius;
    }

    @Override
    public double CalculateCircumference() {
        return 2*3.14*Radius;
    }
}
