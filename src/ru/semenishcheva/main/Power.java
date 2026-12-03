package ru.semenishcheva.main;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class Power {
    private double lastResult;

    public Power() {
        this.lastResult = 0;
    }

    public double calculate(String x, String y) {
        lastResult = pow(parseInt(x.trim()), parseInt(y.trim()));
        return lastResult;
    }

    public double getLastResult() {
        return lastResult;
    }

    @Override
    public String toString() {
        return "Возведение в степень, последний результат: " + lastResult;
    }
}
