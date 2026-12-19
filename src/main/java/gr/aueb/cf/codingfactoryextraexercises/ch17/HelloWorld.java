package gr.aueb.cf.codingfactoryextraexercises.ch17;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Map;
import java.util.TreeMap;

public class HelloWorld {
    public static void main(String[] args) {


        LinkedList<Character> chars = new LinkedList<>();       // ποιος τύπος;

        try (BufferedReader reader = new BufferedReader(new FileReader("src/main/java/gr/aueb/cf/codingfactoryextraexercises/ch17/text.txt"))) {
            int ch;
            while ((ch = reader.read()) != -1) {
                chars.addLast((char) ch);
                if (!Character.isWhitespace(ch)) {
                    chars.addLast((char) ch);
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }


        Map<Character, Integer> counts = new TreeMap<>();

        for (Character c : chars) {
            counts.put(c, counts.getOrDefault(c, 0) + 1);
        }

        System.out.println(counts);

        int total = chars.size();
        System.out.println(chars);

        // πόσα στοιχεία έχει η λίστα;

        for (Map.Entry<Character, Integer> e : counts.entrySet()) {
            double percent = e.getValue() * 100.0 / total;       // ποιος αριθμός, για να μην κόψει δεκαδικά;
            System.out.printf("%s -> %d (%.1f%%)%n", e.getKey(), e.getValue(), percent);
        }

        counts.entrySet().stream()                                    // 1. ποια μέθοδος δίνει τα ζευγάρια του Map;
                .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue()))      // 2. φθίνουσα με βάση το πλήθος
                .forEach(e -> System.out.printf("%s -> %d (%.1f%%)%n",
                        e.getKey(), e.getValue(), e.getValue() * 100.0 / total));

    }

}

