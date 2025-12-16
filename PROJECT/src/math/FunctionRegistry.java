package math;

import java.util.HashMap;
import java.util.Map;

public class FunctionRegistry {

    public static final Map<String, Function> FUNCTIONS = new HashMap<>();

    static {
        // DEGREE MODE trigonometry
        FUNCTIONS.put("sin", x -> Math.sin(Math.toRadians(x)));
        FUNCTIONS.put("cos", x -> Math.cos(Math.toRadians(x)));
        FUNCTIONS.put("tan", x -> Math.tan(Math.toRadians(x)));

        // Base-10 logarithm
        FUNCTIONS.put("log", x -> Math.log10(x));

        // Square root
        FUNCTIONS.put("sqrt", x -> Math.sqrt(x));
    }
}