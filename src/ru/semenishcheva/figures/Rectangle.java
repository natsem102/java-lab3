package ru.semenishcheva.figures;

public class Rectangle extends Figure {
    private final Point topLeft;
    private final double width;
    private final double height;

    public Rectangle(Point topLeft, double width, double height) {
        super("Прямоугольник");
        if (topLeft == null) {
            throw new IllegalArgumentException("Левый верхний угол прямоугольника не задан");
        }
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Стороны прямоугольника должны быть больше нуля");
        }
        this.topLeft = topLeft.clone();
        this.width = width;
        this.height = height;
    }

    public Point getTopLeft() { return topLeft.clone(); }
    public double getWidth() { return width; }
    public double getHeight() { return height; }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public String toString() {
        return getTitle() + " в точке " + topLeft + " со сторонами " + Point.fmt(width) + " и " + Point.fmt(height);
    }
}
