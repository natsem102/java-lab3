package ru.semenishcheva.main;

import ru.semenishcheva.figures.Figure;

public class AreaCalculator {
    private double lastTotal;

    public AreaCalculator() {
        this.lastTotal = 0;
    }

    public double totalArea(Figure... figures) {
        double sum = 0;
        for (Figure figure : figures) {
            sum += figure.area();
        }
        lastTotal = sum;
        return sum;
    }

    public double getLastTotal() {
        return lastTotal;
    }

    @Override
    public String toString() {
        return "Калькулятор площади, последний результат: " + lastTotal;
    }
}
