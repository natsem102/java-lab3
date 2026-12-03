package ru.semenishcheva.figures;

public class Circle extends Figure {
    private final Point center;
    private final double radius;

    public Circle(Point center, double radius) {
        super("Круг");
        if (center == null) {
            throw new IllegalArgumentException("Центр круга не задан");
        }
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус круга должен быть больше нуля");
        }
        this.center = center.clone();
        this.radius = radius;
    }

    public Point getCenter() { return center.clone(); }
    public double getRadius() { return radius; }

    @Override
    public double area() {
        return Math.PI * radius * radius;
    }

    @Override
    public String toString() {
        return getTitle() + " с центром в точке " + center + " и радиусом " + Point.fmt(radius);
    }
}
