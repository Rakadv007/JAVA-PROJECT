package core;

import math.FunctionRegistry;
import math.OperatorTable;
import java.util.*;

public class Evaluator {

    public static double eval(List<String> rpn) {

        Stack<Double> stack = new Stack<>();

        for (String t : rpn) {

            if (t.matches("\\d+(\\.\\d+)?")) {
                stack.push(Double.parseDouble(t));
            }

            else if (FunctionRegistry.FUNCTIONS.containsKey(t)) {
                double v = stack.pop();
                stack.push(FunctionRegistry.FUNCTIONS.get(t).apply(v));
            }

            else if (OperatorTable.OPS.containsKey(t)) {
                double b = stack.pop();
                double a = stack.pop();
                stack.push(OperatorTable.OPS.get(t).apply(a, b));
            }
        }

        return stack.pop();
    }
}