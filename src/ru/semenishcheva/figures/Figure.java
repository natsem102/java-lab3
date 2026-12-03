package ru.semenishcheva.figures;

public abstract class Figure {
    private final String title;

    protected Figure(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public abstract double area();

    @Override
    public String toString() {
        return title;
    }
}
