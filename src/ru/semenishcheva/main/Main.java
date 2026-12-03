package ru.semenishcheva.main;

import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import ru.semenishcheva.phonebook.PhoneBook;
import ru.semenishcheva.students.Student;
import ru.semenishcheva.figures.Circle;
import ru.semenishcheva.figures.Figure;
import ru.semenishcheva.figures.Point;
import ru.semenishcheva.figures.Point3D;
import ru.semenishcheva.figures.Rectangle;
import ru.semenishcheva.figures.Square;
import ru.semenishcheva.figures.Triangle;

public class Main {
    private final String[] args;
    private final ConsoleInput in;
    private final AreaCalculator calculator = new AreaCalculator();
    private final Power power = new Power();

    public Main(String[] args, ConsoleInput in) {
        this.args = args;
        this.in = in;
    }

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        Main app = new Main(args, new ConsoleInput(scanner));
        try {
            app.run();
        } catch (IllegalStateException e) {
            System.out.println();
            System.out.println(e.getMessage() + ". Программа завершена.");
        }
    }

    private void run() {
        while (true) {
            System.out.println();
            System.out.println("=== Лабораторная работа №3 ===");
            System.out.println("1. Студент и оценки (2-5)");
            System.out.println("2. Телефонный справочник");
            System.out.println("3. Трёхмерная точка");
            System.out.println("4. Сравнение и клонирование точек");
            System.out.println("5. Фигуры и общая площадь");
            System.out.println("6. Возведение в степень");
            System.out.println("0. Выход");
            int choice = in.readInt("Выберите пункт: ", 0, 6);
            try {
                switch (choice) {
                    case 1 -> studentDemo();
                    case 2 -> phoneBookDemo();
                    case 3 -> point3DDemo();
                    case 4 -> pointCompareDemo();
                    case 5 -> figuresDemo();
                    case 6 -> powerDemo();
                    default -> {
                        System.out.println("До свидания!");
                        return;
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void studentDemo() {
        Student student = new Student(in.readLine("Имя студента: "));
        System.out.println("Вводите оценки от 2 до 5. Для завершения введите 0.");
        while (true) {
            int grade = in.readInt("Оценка: ");
            if (grade == 0) {
                break;
            }
            try {
                student.addGrade(grade);
                System.out.println("Оценка добавлена.");
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
        System.out.println(student);
        System.out.printf("Средний балл: %.2f, отличник: %s%n", student.getAverage(), student.isExcellent() ? "да" : "нет");
        int[] copy = student.getGrades();
        if (copy.length > 0) {
            copy[0] = 100;
            System.out.println("Изменили полученный список оценок, но у студента всё осталось прежним: " + student);
        }
        try {
            student.setGrades(new int[]{5, 6});
        } catch (IllegalArgumentException e) {
            System.out.println("Задать список с оценкой 6 тоже нельзя: " + e.getMessage());
        }
    }

    private void phoneBookDemo() {
        PhoneBook book = new PhoneBook();
        while (true) {
            System.out.println();
            System.out.println("--- Телефонный справочник ---");
            System.out.println("1. Добавить контакт");
            System.out.println("2. Удалить контакт по имени");
            System.out.println("3. Найти телефон по имени");
            System.out.println("4. Проверить, есть ли имя или телефон");
            System.out.println("5. Количество контактов");
            System.out.println("6. Показать справочник");
            System.out.println("7. Показать массивы пар, телефонов и имён");
            System.out.println("8. Найти имена по началу названия");
            System.out.println("0. Назад");
            int choice = in.readInt("Выберите пункт: ", 0, 8);
            try {
                switch (choice) {
                    case 1 -> {
                        String phone = in.readLine("Телефон: ");
                        String name = in.readLine("Имя: ");
                        String old = book.add(phone, name);
                        if (old == null) {
                            System.out.println("Контакт добавлен.");
                        } else {
                            System.out.println("Имя уже было в справочнике, телефон заменён. Старый телефон: " + old);
                        }
                    }
                    case 2 -> {
                        String name = in.readLine("Имя для удаления: ");
                        System.out.println(book.remove(name) ? "Контакт удалён." : "Такого контакта нет.");
                    }
                    case 3 -> {
                        String name = in.readLine("Имя: ");
                        String phone = book.getPhone(name);
                        System.out.println(phone == null ? "Такого контакта нет." : "Телефон: " + phone);
                    }
                    case 4 -> {
                        String phone = in.readLine("Телефон для проверки: ");
                        String name = in.readLine("Имя для проверки: ");
                        System.out.println("Телефон " + (book.hasPhone(phone) ? "есть" : "не найден"));
                        System.out.println("Имя " + (book.hasName(name) ? "есть" : "не найдено"));
                    }
                    case 5 -> System.out.println("Контактов: " + book.size());
                    case 6 -> System.out.println(book);
                    case 7 -> {
                        System.out.println("Пары: " + String.join("; ", book.pairs()));
                        System.out.println("Телефоны: " + String.join("; ", book.phones()));
                        System.out.println("Имена: " + String.join("; ", book.names()));
                    }
                    case 8 -> {
                        String prefix = in.readLine("Начало имени: ");
                        String[] found = book.namesStartingWith(prefix);
                        System.out.println(found.length == 0 ? "Ничего не найдено." : "Найдено: " + String.join(", ", found));
                    }
                    default -> {
                        return;
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void point3DDemo() {
        Point3D point = in.readPoint3D("Введите координаты трёхмерной точки:");
        System.out.println("Создана точка " + point);
        System.out.println("x = " + point.getX() + ", y = " + point.getY() + ", z = " + point.getZ());
        point.setZ(in.readDouble("Новое значение z: "));
        System.out.println("После изменения: " + point);
    }

    private void pointCompareDemo() {
        Point first = in.readPoint("Введите первую точку:");
        Point copy = first.clone();
        System.out.println("Клон первой точки: " + copy);
        System.out.println("Это один и тот же объект: " + (first == copy));
        System.out.println("Координаты совпадают (equals): " + first.equals(copy));
        copy.setX(in.readDouble("Новое значение x для клона: "));
        System.out.println("Оригинал: " + first + ", клон: " + copy);
        System.out.println("Теперь точки одинаковы: " + first.equals(copy));
        Point second = in.readPoint("Введите вторую точку для сравнения с первой:");
        System.out.println("Первая и вторая точки одинаковы: " + first.equals(second));
        Point3D flat = new Point3D(first.getX(), first.getY(), 0);
        System.out.println("Трёхмерная точка " + flat + " и двумерная " + first + " одинаковы: " + first.equals(flat));
    }

    private void figuresDemo() {
        List<Figure> figures = new ArrayList<>();
        while (true) {
            System.out.println();
            System.out.println("--- Фигуры ---");
            System.out.println("1. Добавить круг");
            System.out.println("2. Добавить квадрат");
            System.out.println("3. Добавить прямоугольник");
            System.out.println("4. Добавить треугольник");
            System.out.println("5. Показать фигуры");
            System.out.println("6. Посчитать общую площадь");
            System.out.println("0. Назад");
            int choice = in.readInt("Выберите пункт: ", 0, 6);
            try {
                switch (choice) {
                    case 1 -> {
                        Point center = in.readPoint("Центр круга:");
                        double radius = in.readDouble("Радиус: ");
                        addFigure(figures, new Circle(center, radius));
                    }
                    case 2 -> {
                        Point corner = in.readPoint("Левый верхний угол квадрата:");
                        double side = in.readDouble("Сторона: ");
                        addFigure(figures, new Square(corner, side));
                    }
                    case 3 -> {
                        Point corner = in.readPoint("Левый верхний угол прямоугольника:");
                        double width = in.readDouble("Ширина: ");
                        double height = in.readDouble("Высота: ");
                        addFigure(figures, new Rectangle(corner, width, height));
                    }
                    case 4 -> {
                        Point a = in.readPoint("Вершина A:");
                        Point b = in.readPoint("Вершина B:");
                        Point c = in.readPoint("Вершина C:");
                        addFigure(figures, new Triangle(a, b, c));
                    }
                    case 5 -> {
                        if (figures.isEmpty()) {
                            System.out.println("Фигур пока нет.");
                        }
                        for (int i = 0; i < figures.size(); i++) {
                            System.out.println((i + 1) + ". " + figures.get(i));
                        }
                    }
                    case 6 -> {
                        double total = calculator.totalArea(figures.toArray(new Figure[0]));
                        System.out.printf("Общая площадь %d фигур: %.2f%n", figures.size(), total);
                    }
                    default -> {
                        return;
                    }
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private void addFigure(List<Figure> figures, Figure figure) {
        figures.add(figure);
        System.out.printf("Добавлено: %s, площадь %.2f%n", figure, figure.area());
    }

    private void powerDemo() {
        String x;
        String y;
        if (args.length >= 2) {
            x = args[0];
            y = args[1];
            System.out.println("Используются параметры командной строки: " + x + " и " + y);
            try {
                System.out.println(x + " в степени " + y + " = " + power.calculate(x, y));
                return;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: параметры командной строки должны быть целыми числами.");
            }
        }
        while (true) {
            x = in.readLine("Основание X (целое число): ");
            y = in.readLine("Показатель Y (целое число): ");
            try {
                System.out.println(x + " в степени " + y + " = " + power.calculate(x, y));
                return;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: нужно ввести целые числа, попробуйте ещё раз.");
            }
        }
    }

    @Override
    public String toString() {
        return "Главный класс лабораторной работы, параметров командной строки: " + args.length;
    }
}
