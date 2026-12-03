package ru.semenishcheva.figures;

import java.util.Objects;

public class Point3D extends Point {
    private double z;

    public Point3D(double x, double y, double z) {
        super(x, y);
        this.z = z;
    }

    public double getZ() { return z; }
    public void setZ(double z) { this.z = z; }

    @Override
    public boolean equals(Object o) {
        return super.equals(o) && Double.compare(z, ((Point3D) o).z) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), z);
    }

    @Override
    public Point3D clone() {
        return (Point3D) super.clone();
    }

    @Override
    public String toString() {
        return "{" + fmt(getX()) + ";" + fmt(getY()) + ";" + fmt(z) + "}";
    }
}
