public class Main {
    public static void main(String[] args) {
        int width = 4;
        int height = 6;

        Figure square = new Figure(width, height);
        Figure rectangle = new Figure(width, height);

        int area1 = square.getAreaSquare();
        int area2 = rectangle.getAreaRectangle();

        System.out.println("Area of a rectangle with width " + width + " and height " + height + " is " + area2);
        System.out.println("Area of a square with width " + width + " is " + area1);
    }
}
