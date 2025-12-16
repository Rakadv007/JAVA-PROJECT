package core;

import java.util.*;
import java.util.regex.*;

public class Tokenizer {

    private static final Pattern TOKEN =
        Pattern.compile("\\d+(\\.\\d+)?|[a-zA-Z]+|[()+\\-*/^]");

    public static List<String> tokenize(String expr) {
        List<String> tokens = new ArrayList<>();
        Matcher m = TOKEN.matcher(expr.replaceAll("\\s+", ""));
        while (m.find()) tokens.add(m.group());
        return tokens;
    }
}