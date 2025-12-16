package app;

import core.*;
import java.util.*;

public class CalculatorCLI {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Scientific Calculator (CLI)");
        System.out.println("Type 'exit' to quit");

        while (true) {
            System.out.print("> ");
            String expr = sc.nextLine();

            if (expr.equalsIgnoreCase("exit"))
                break;

            try {
                List<String> tokens = Tokenizer.tokenize(expr);
                List<String> rpn = ShuntingYard.toRPN(tokens);
                double result = Evaluator.eval(rpn);

                System.out.println(result);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        sc.close();
    }
}