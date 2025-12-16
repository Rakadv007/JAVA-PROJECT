package core;

import math.OperatorTable;
import math.FunctionRegistry;

import java.util.*;

public class ShuntingYard {

    public static List<String> toRPN(List<String> tokens) {

        List<String> output = new ArrayList<>();
        Stack<String> stack = new Stack<>();

        for (String token : tokens) {

            if (token.matches("\\d+(\\.\\d+)?")) {
                output.add(token);
            }

            else if (FunctionRegistry.FUNCTIONS.containsKey(token)) {
                stack.push(token);
            }

            else if (OperatorTable.OPS.containsKey(token)) {
                while (!stack.isEmpty()
                        && OperatorTable.OPS.containsKey(stack.peek())) {

                    var o1 = OperatorTable.OPS.get(token);
                    var o2 = OperatorTable.OPS.get(stack.peek());

                    if ((o1.leftAssociative() && o1.precedence() <= o2.precedence())
                            || (!o1.leftAssociative() && o1.precedence() < o2.precedence())) {
                        output.add(stack.pop());
                    } else break;
                }
                stack.push(token);
            }

            else if (token.equals("(")) {
                stack.push(token);
            }

            else if (token.equals(")")) {
                while (!stack.isEmpty() && !stack.peek().equals("(")) {
                    output.add(stack.pop());
                }
                stack.pop(); 

                if (!stack.isEmpty() && FunctionRegistry.FUNCTIONS.containsKey(stack.peek())) {
                    output.add(stack.pop());
                }
            }
        }

        while (!stack.isEmpty()) {
            output.add(stack.pop());
        }

        return output;
    }
}