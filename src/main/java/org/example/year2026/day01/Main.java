package org.example.year2026.day01;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;
import java.util.TreeMap;

public class Main {
    static void main() throws IOException {

        Path pathToInput = Path.of("src/main/resources/2026/day01/input.txt");

        var treeMap = new TreeMap<Integer, Integer>();

        try (
            BufferedReader reader = new BufferedReader(new FileReader(pathToInput.toFile()));
        ) {
            String line;

            while ((line = reader.readLine()) != null) {
                Integer number = Integer.valueOf(line);

                if (treeMap.containsKey(number)) {
                    treeMap.replace(number, treeMap.get(number) +1);
                } else {
                    treeMap.put(number, 1);
                }
            }
        }

        var threeMostCommonEntries = treeMap.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByValue().reversed())
                .limit(3)
                .toList();
        var first = threeMostCommonEntries.getFirst();
        var second = threeMostCommonEntries.get(1);
        var third = threeMostCommonEntries.getLast();

        System.out.println("Three most common numbers:");
        System.out.printf("%d with %d occurrences\n", first.getKey(), first.getValue());
        System.out.printf("%d with %d occurrences\n", second.getKey(), second.getValue());
        System.out.printf("%d with %d occurrences\n", third.getKey(), third.getValue());

        System.out.println();

        System.out.printf("Sum: %d * %d * %d\n", first.getKey(), second.getKey(), third.getKey());
        System.out.printf("answer: %d\n", first.getKey() * second.getKey() * third.getKey());

        System.out.println();
        // part two

        var threeLeastCommonEntries = treeMap.entrySet().stream()
                .sorted(Map.Entry.comparingByValue())
                .limit(3)
                .toList();
        first = threeLeastCommonEntries.getFirst();
        second = threeLeastCommonEntries.get(1);
        third = threeLeastCommonEntries.getLast();

        System.out.println("Three least common numbers:");
        System.out.printf("%d with %d occurrences\n", first.getKey(), first.getValue());
        System.out.printf("%d with %d occurrences\n", second.getKey(), second.getValue());
        System.out.printf("%d with %d occurrences\n", third.getKey(), third.getValue());

        System.out.printf("Sum: %d * %d * %d\n", first.getKey(), second.getKey(), third.getKey());
        System.out.printf("answer: %d\n", first.getKey() * second.getKey() * third.getKey());
    }
}
