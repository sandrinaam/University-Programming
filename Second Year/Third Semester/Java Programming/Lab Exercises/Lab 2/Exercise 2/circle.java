import java.util.Scanner;

public class Circle {
    private double radius;

    public Circle(double radius){
        this.radius = radius;
    }

    public double GetArea(double radius){
        return 3.14 * radius * radius;
    }
}
