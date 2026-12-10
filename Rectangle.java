public class Rectangle extends Shape{
   private double High;
    private double width;
    public Rectangle(double High ,double width){
        super();
        this.High=High;
        this.width=width;
    }

    public Rectangle(int x,int y,double high, double width) {
        super(x,y);
        High = high;
        this.width = width;
    }

    public double getHigh() {
        return High;
    }

    public void setHigh(double high) {
        High = high;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }


    public double calculateArea() {
        return High*width;
    }


    public double CalculateCircumference() {
        return 2*(High*width);
    }
}
