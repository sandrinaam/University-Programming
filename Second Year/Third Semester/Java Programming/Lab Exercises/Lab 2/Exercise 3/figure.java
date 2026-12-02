public class Figure {
    private int width;
    private int height;

    public Figure(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getAreaRectangle() {
        return width * height;
    }

    public int getAreaSquare() {
        return width * width;
    }
}
