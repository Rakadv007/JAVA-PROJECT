package math;

import java.util.HashMap;
import java.util.Map;

public class OperatorTable {

    public static final Map<String, Operator> OPS = new HashMap<>();

    static {
        OPS.put("+", new Operator() {
            public double apply(double a, double b) { return a + b; }
            public int precedence() { return 1; }
            public boolean leftAssociative() { return true; }
        });

        OPS.put("-", new Operator() {
            public double apply(double a, double b) { return a - b; }
            public int precedence() { return 1; }
            public boolean leftAssociative() { return true; }
        });

        OPS.put("*", new Operator() {
            public double apply(double a, double b) { return a * b; }
            public int precedence() { return 2; }
            public boolean leftAssociative() { return true; }
        });

        OPS.put("/", new Operator() {
            public double apply(double a, double b) { return a / b; }
            public int precedence() { return 2; }
            public boolean leftAssociative() { return true; }
        });

        OPS.put("^", new Operator() {
            public double apply(double a, double b) { return Math.pow(a, b); }
            public int precedence() { return 3; }
            public boolean leftAssociative() { return false; }
        });
    }
}