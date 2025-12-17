package org.example;

public class Quadratic {
    private final double a, b, c;

    public Quadratic(double a, double b, double c) {
        if (a == 0) throw new IllegalArgumentException("The coefficient 'a' can't equals 0");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double[] solve() {
        double disc = b * b - 4 * a * c;
        if (disc < 0) return new double[0];
        if (disc == 0) return new double[]{-b / (2 * a)};

        return new double[]{
                (-b + Math.sqrt(disc)) / (2 * a),
                (-b - Math.sqrt(disc)) / (2 * a)
        };
    }
}