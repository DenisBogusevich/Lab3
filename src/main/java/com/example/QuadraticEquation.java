package com.example;

// [B]03.02
public class QuadraticEquation {
    private final double a, b, c;

    public QuadraticEquation(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double[] roots() {
        if (a == 0) {
            if (b == 0) return new double[0];
            return new double[]{-c / b};
        }
        double d = b * b - 4 * a * c;
        if (d < 0) return new double[0];
        if (d == 0) return new double[]{-b / (2 * a)};
        double sqrt = Math.sqrt(d);
        return new double[]{
                (-b + sqrt) / (2 * a),
                (-b - sqrt) / (2 * a)
        };
    }

    public double extremumX() {
        if (a == 0) throw new IllegalStateException();
        return -b / (2 * a);
    }

    public double extremumY() {
        double x = extremumX();
        return a * x * x + b * x + c;
    }

    public static QuadraticEquation maxRootEquation(QuadraticEquation[] arr) {
        QuadraticEquation res = null;
        double max = Double.NEGATIVE_INFINITY;

        for (QuadraticEquation q : arr) {
            for (double r : q.roots()) {
                if (r > max) {
                    max = r;
                    res = q;
                }
            }
        }
        return res;
    }
}
