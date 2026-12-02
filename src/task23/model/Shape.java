package task23.model;

import java.io.Serializable;
import java.util.Locale;

public abstract class Shape implements Drawable, Serializable {
    private static final long serialVersionUID = 1L;
    protected String shapeColor;

    public Shape(String shapeColor) {
        this.shapeColor = shapeColor;
    }

    public String getShapeColor() {
        return shapeColor;
    }

    public abstract double calcArea();

    @Override
    public String toString() {
        return "color=" + shapeColor + ", area=" + String.format(Locale.US, "%.2f", calcArea());
    }
}
