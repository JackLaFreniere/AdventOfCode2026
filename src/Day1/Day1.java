package src.Day1;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import src.Day;
import src.FileReader;

public class Day1 implements Day {
    @Override
    public void run() throws FileNotFoundException {
        List<String> lines = FileReader.readFile("src/Day1/final.txt");

        solvePart1(new ArrayList<>(lines));
        solvePart2(new ArrayList<>(lines));
    }

    private static void solvePart1(List<String> lines) {
        // Frequency counter of each ID
        Map<Integer, Integer> frequency = new HashMap<>();

        // Find the frequency of each ID
        for (String line : lines) {
            int id = Integer.parseInt(line);

            if (frequency.get(id) == null) {
                frequency.put(id, 1);
            } else {
                frequency.put(id, frequency.get(id) + 1);
            }
        }

        // Turn the IDs into a List and sort them by frequency
        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(frequency.entrySet());
        list.sort(Map.Entry.comparingByValue());
        int size = list.size();

        // System.out.println("Day 1 Part 1 Answer");
        // System.out.println("Three most common IDs: " + list.subList(size - 3, size).toString());
        // System.out.println("Final value: " + (list.get(size - 1).getKey() * list.get(size - 2).getKey() * list.get(size - 3).getKey()));

        System.out.println("Day 1, Part 1 Answer: " + (list.get(size - 1).getKey() * list.get(size - 2).getKey() * list.get(size - 3).getKey()));
    }

    private static void solvePart2(List<String> lines) {
        // Frequency counter of each ID
        Map<Integer, Integer> frequency = new HashMap<>();

        // Find the frequency of each ID
        for (String line : lines) {
            int id = Integer.parseInt(line);

            if (frequency.get(id) == null) {
                frequency.put(id, 1);
            } else {
                frequency.put(id, frequency.get(id) + 1);
            }
        }

        // Turn the IDs into a List and sort them by frequency
        List<Map.Entry<Integer, Integer>> list = new ArrayList<>(frequency.entrySet());
        list.sort(Map.Entry.comparingByValue());

        // System.out.println("Day 1 Part 2 Answer");
        // System.out.println("Three least common IDs: " + list.subList(0, 3).toString());
        // System.out.println("Final value: " + (list.get(0).getKey() * list.get(1).getKey() * list.get(2).getKey()));

        System.out.println("Day 1, Part 2 Answer: " + (list.get(0).getKey() * list.get(1).getKey() * list.get(2).getKey()));
    }
}