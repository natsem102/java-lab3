package ru.semenishcheva.main;

import java.util.NoSuchElementException;
import java.util.Scanner;

import ru.semenishcheva.figures.Point;
import ru.semenishcheva.figures.Point3D;

public class ConsoleInput {
    private final Scanner scanner;

    public ConsoleInput(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readLine(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Ошибка: строка не должна быть пустой, попробуйте ещё раз.");
        }
    }

    public int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: нужно ввести целое число, попробуйте ещё раз.");
            }
        }
    }

    public int readInt(String prompt, int min, int max) {
        while (true) {
            int value = readInt(prompt);
            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Ошибка: число должно быть от " + min + " до " + max + ".");
        }
    }

    public double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = nextLine().trim().replace(',', '.');
            try {
                double value = Double.parseDouble(line);
                if (!Double.isNaN(value) && !Double.isInfinite(value)) {
                    return value;
                }
            } catch (NumberFormatException e) {
            }
            System.out.println("Ошибка: нужно ввести число, например 2.5, попробуйте ещё раз.");
        }
    }

    public Point readPoint(String title) {
        System.out.println(title);
        double x = readDouble("  x = ");
        double y = readDouble("  y = ");
        return new Point(x, y);
    }

    public Point3D readPoint3D(String title) {
        System.out.println(title);
        double x = readDouble("  x = ");
        double y = readDouble("  y = ");
        double z = readDouble("  z = ");
        return new Point3D(x, y, z);
    }

    private String nextLine() {
        try {
            return scanner.nextLine();
        } catch (NoSuchElementException e) {
            throw new IllegalStateException("Ввод завершён");
        }
    }

    @Override
    public String toString() {
        return "Ввод с клавиатуры";
    }
}
