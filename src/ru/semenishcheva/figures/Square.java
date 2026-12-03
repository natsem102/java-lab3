package ru.semenishcheva.figures;

public class Square extends Figure {
    private final Point topLeft;
    private final double side;

    public Square(Point topLeft, double side) {
        super("Квадрат");
        if (topLeft == null) {
            throw new IllegalArgumentException("Левый верхний угол квадрата не задан");
        }
        if (side <= 0) {
            throw new IllegalArgumentException("Сторона квадрата должна быть больше нуля");
        }
        this.topLeft = topLeft.clone();
        this.side = side;
    }

    public Square(double x, double y, double side) {
        this(new Point(x, y), side);
    }

    public Point getTopLeft() { return topLeft.clone(); }
    public double getSide() { return side; }

    @Override
    public double area() {
        return side * side;
    }

    @Override
    public String toString() {
        return getTitle() + " в точке " + topLeft + " со стороной " + Point.fmt(side);
    }
}
