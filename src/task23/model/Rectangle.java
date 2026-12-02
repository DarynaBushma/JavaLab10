package task23.model;

import java.util.Locale;

public class Rectangle extends Shape {
    private final double width;
    private final double height;

    public Rectangle(String shapeColor, double width, double height) {
        super(shapeColor);
        this.width = width;
        this.height = height;
    }

    @Override
    public double calcArea() {
        return width * height;
    }

    @Override
    public void draw() {
        System.out.println("Rectangle: " + shapeColor);
    }

    @Override
    public String toString() {
        return "Rectangle [" + super.toString() + ", width=" + String.format(Locale.US, "%.2f", width)
                + ", height=" + String.format(Locale.US, "%.2f", height) + "]";
    }
}
