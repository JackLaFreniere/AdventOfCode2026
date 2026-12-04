package src.Day2;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import src.Day;
import src.FileReader;

public class Day2 implements Day {
    @Override 
    public void run() throws FileNotFoundException {
        List<String> lines = FileReader.readFile("src/Day2/final.txt");

        solvePart1(new ArrayList<>(lines));
        solvePart2(new ArrayList<>(lines));
    }

    private static void solvePart1(List<String> lines) {
        Map<String, Integer> colors = new HashMap<>(Map.of(
            "r", 0,
            "o", 1,
            "y", 2,
            "g", 3, 
            "b", 4,
            "v", 5
        ));

        int location = 0;
        int distance = 0;
        String instructions = lines.get(0);
        for (int i = 0; i < instructions.length(); i++) {
            int color = colors.get(instructions.substring(i, i + 1));
            if (color == location) {
                distance += 6;
            } else if (color > location) {
                distance += color - location;
            } else {
                distance += 6 - (location - color);                
            }
            
            location = color;
        }

        System.out.println("Day 2, Part 1 Answer: " + distance);
    }

    private static void solvePart2(List<String> lines) {
        Map<String, Integer> colors = new HashMap<>(Map.of(
            "r", 0,
            "o", 1,
            "y", 2,
            "g", 3, 
            "b", 4,
            "v", 5
        ));

        Map<String, Integer> order = new HashMap<>(Map.of(
            "r", 0,
            "o", 5,
            "y", 4,
            "g", 3,
            "b", 2,
            "v", 1
        ));

        int location = 0;
        int distance = 0;
        String instructions = lines.get(0);

        List<String> list = Arrays.asList(instructions.split(""));
        list.sort(Comparator.comparing(order::get));

        for (int i = 0; i < list.size(); i++) {
            int color = colors.get(list.get(i));
            if (color == location) {
                distance += 6;
            } else if (color > location) {
                distance += color - location;
            } else {
                distance += 6 - (location - color);                
            }
            
            location = color;
        }

        System.out.println("Day 2, Part 2 Answer: " + distance);
    }
}