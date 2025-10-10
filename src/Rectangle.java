public class Rectangle {
    private double length; //(длина)
    private double width; //(ширина)
public Rectangle (double length, double width) {
    this.length = length;
    this.width = width;
}
void calculateArea(){
    double S = length*width;
    System.out.println(String.format("Площадь фигуры = %.2f", S));
}
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }
}
