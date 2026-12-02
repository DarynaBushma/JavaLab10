package task23.model;

import java.util.Locale;

public class Triangle extends Shape {
    private final double base;
    private final double height;

    public Triangle(String shapeColor, double base, double height) {
        super(shapeColor);
        this.base = base;
        this.height = height;
    }

    @Override
    public double calcArea() {
        return 0.5 * base * height;
    }

    @Override
    public void draw() {
        System.out.println("Triangle: " + shapeColor);
    }

    @Override
    public String toString() {
        return "Triangle  [" + super.toString() + ", base=" + String.format(Locale.US, "%.2f", base)
                + ", height=" + String.format(Locale.US, "%.2f", height) + "]";
    }
}
