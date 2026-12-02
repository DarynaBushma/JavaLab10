package task23.model;

import java.util.Locale;

public class Circle extends Shape {
    private final double radius;

    public Circle(String shapeColor, double radius) {
        super(shapeColor);
        this.radius = radius;
    }

    @Override
    public double calcArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public void draw() {
        System.out.println("Circle: " + shapeColor);
    }

    @Override
    public String toString() {
        return "Circle    [" + super.toString() + ", radius=" + String.format(Locale.US, "%.2f", radius) + "]";
    }
}
