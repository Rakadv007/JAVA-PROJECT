package util;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class HistoryManager {

    private static final List<String> history = new ArrayList<>();

    public static void add(String entry) {
        history.add(entry);

        try (FileWriter fw = new FileWriter("calc_history.txt", true)) {
            fw.write(entry + System.lineSeparator());
        } catch (IOException e) {
            System.err.println("Failed to write history");
        }
    }

    public static void print() {
        history.forEach(System.out::println);
    }
}