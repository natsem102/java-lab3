package ru.semenishcheva.figures;

public class Triangle extends Figure {
    private final Point a;
    private final Point b;
    private final Point c;

    public Triangle(Point a, Point b, Point c) {
        super("Треугольник");
        if (a == null || b == null || c == null) {
            throw new IllegalArgumentException("Все три вершины треугольника должны быть заданы");
        }
        if (doubledArea(a, b, c) < 1e-12) {
            throw new IllegalArgumentException("Три точки лежат на одной прямой, треугольника не получится");
        }
        this.a = a.clone();
        this.b = b.clone();
        this.c = c.clone();
    }

    private static double doubledArea(Point a, Point b, Point c) {
        return Math.abs((b.getX() - a.getX()) * (c.getY() - a.getY())
                - (c.getX() - a.getX()) * (b.getY() - a.getY()));
    }

    public Point getA() { return a.clone(); }
    public Point getB() { return b.clone(); }
    public Point getC() { return c.clone(); }

    @Override
    public double area() {
        return doubledArea(a, b, c) / 2;
    }

    @Override
    public String toString() {
        return getTitle() + " с вершинами " + a + ", " + b + ", " + c;
    }
}
