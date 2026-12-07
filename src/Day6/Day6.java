package src.Day6;

import java.io.FileNotFoundException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import src.Day;
import src.FileReader;

public class Day6 implements Day {
    @Override 
    public void run() throws FileNotFoundException {
        List<String> lines = FileReader.readFile("src/Day6/final.txt");

        solvePart1(new ArrayList<>(lines));
        solvePart2(new ArrayList<>(lines));
    }

    private static void solvePart1(List<String> lines) {
        Map<String, List<String>> lightMap = new HashMap<>();
        for (String line : lines) {
            String [] parts = line.split("-");
            String key = parts[0];
            List<String> ids = new ArrayList<>(Arrays.asList(parts[1].split(",")));
            lightMap.put(key, ids);
        }

        List<String> keys = new ArrayList<>(lightMap.keySet());
        for (String key : keys) {
            List<String> values = new ArrayList<>(lightMap.get(key));
            for (String value : values) {
                lightMap.putIfAbsent(value, new ArrayList<>());

                if (!lightMap.get(value).contains(key)) {
                    lightMap.get(value).add(key);
                }
            }
        }

        while (lightMap.size() != 1) {
            List<String> edges = new ArrayList<>();
            for (String light : lightMap.keySet()) {
                if (lightMap.get(light).size() <= 3) {
                    edges.add(light);
                }
            }

            for (String node : edges) {
                for (String connected : lightMap.get(node)) {
                    lightMap.get(connected).remove(node);
                }
                
                lightMap.remove(node);
            }
        }

        System.out.println("Day 6, Part 1 Answer: " + lightMap.keySet().toArray()[0]);
    }

    private static void solvePart2(List<String> lines) {
        Map<String, List<String>> lightMap = new HashMap<>();
        for (String line : lines) {
            String [] parts = line.split("-");
            String key = parts[0];
            List<String> ids = new ArrayList<>(Arrays.asList(parts[1].split(",")));
            lightMap.put(key, ids);
        }

        List<String> keys = new ArrayList<>(lightMap.keySet());
        for (String key : keys) {
            List<String> values = new ArrayList<>(lightMap.get(key));
            for (String value : values) {
                lightMap.putIfAbsent(value, new ArrayList<>());

                if (!lightMap.get(value).contains(key)) {
                    lightMap.get(value).add(key);
                }
            }
        }

        int size = (int) Math.sqrt(lightMap.size());
        String[][] grid = new String[size][size];
        

        System.out.println("Day 6, Part 2 Answer: " + lightMap.keySet().toArray()[0]);
    }
}