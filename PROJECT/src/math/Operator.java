package math;

public interface Operator {
    double apply(double a, double b);
    int precedence();
    boolean leftAssociative();
}