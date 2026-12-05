package src.Day5;

import java.io.FileNotFoundException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import src.Day;
import src.FileReader;

public class Day5 implements Day {
    @Override 
    public void run() throws FileNotFoundException {
        List<String> lines = FileReader.readFile("src/Day5/final.txt");

        solvePart1(new ArrayList<>(lines));
        solvePart2(new ArrayList<>(lines));
    }

    private static String[] getButtons(List<String> lines) {
        return Arrays.stream(lines.get(0).split(" ")).map(s -> s.substring(1, s.length() - 1)).toArray(String[]::new);
    }

    record Pair(String number, int depth) {}

    private static void solvePart1(List<String> lines) {
        
        String[] buttons = getButtons(lines);
        Set<String> set = new HashSet<>();
        set.add("0");

        ArrayDeque<Pair> visited = new ArrayDeque<>();
        visited.add(new Pair("0", 0));

        while (!visited.isEmpty()) {
            Pair pair = visited.remove();
            tryButtonsPart1(pair.number, pair.depth, buttons, set, visited);
        }

        System.out.println("Day 5, Part 1 Answer: " + set.stream().mapToInt(Integer::parseInt).sum());
    }

    private static void tryButtonsPart1(String oldNumber, int depth, String[] buttons, Set<String> set, ArrayDeque<Pair> visited) {
        if (depth == 3) return;

        for (String button : buttons) {
            String newNumber = new String(oldNumber);

            boolean isInt = false;
            try {
                Integer.parseInt(button);
                isInt = true;
            } catch (Exception exception) {}

            if (isInt) {
                if (newNumber.equals("0")) {
                    newNumber = button;
                } else {
                    newNumber = newNumber + button;
                }
            } else if (button.contains("*")) {
                newNumber = String.valueOf(Integer.parseInt(newNumber) * Integer.parseInt(button.substring(1)));
            } else if (button.contains("/")) {
                newNumber = String.valueOf(Integer.parseInt(newNumber) / Integer.parseInt(button.substring(1)));
            } else if (button.contains("->")) {
                newNumber = newNumber.replaceAll(button.substring(0, 1), button.substring(3));
            } else if (button.equals("oct")) {
                newNumber = Integer.toOctalString(Integer.parseInt(newNumber));
            } else if (button.equals("bksp")) {
                if (newNumber.length() == 1) {
                    newNumber = "0";
                } else {
                    newNumber = newNumber.substring(0, newNumber.length() - 1);
                }
            } else {
                System.out.println("uh oh");
            }

            set.add(newNumber);
            visited.add(new Pair(newNumber, depth + 1));
        }
    }

    private static void solvePart2(List<String> lines) {
        String[] buttons = getButtons(lines);
        Set<Integer> set = new HashSet<>();
        set.add(0);

        ArrayDeque<Integer> visited = new ArrayDeque<>();
        visited.add(0);

        while (!visited.isEmpty()) {
            tryButtonsPart2(visited.remove(), buttons, set, visited);
        }
        
        System.out.println("Day 5, Part 2 Answer: " + set.stream().mapToInt(Integer::intValue).sum());
    }

    private static Set<String> numbers = new HashSet<>();

    private static boolean isNumber(String button) {
        if (numbers.contains(button)) return true;

        try {
            Integer.parseInt(button);
            numbers.add(button);
            return true;
        } catch (Exception exception) {
            return false;
        }
    }

    private static void tryButtonsPart2(int oldNumber, String[] buttons, Set<Integer> set, ArrayDeque<Integer> visited) {
        for (String button : buttons) {
            int newNumber = oldNumber;

            boolean isInt = isNumber(button);

            if (isInt) {
                if (newNumber == 0) {
                    newNumber = Integer.parseInt(button);
                } else {
                    newNumber = newNumber * 10 + Integer.parseInt(button);
                }
            } else if (button.contains("*")) {
                newNumber *= Integer.parseInt(button.substring(1));
            } else if (button.contains("/")) {
                newNumber /= Integer.parseInt(button.substring(1));
            } else if (button.contains("->")) {
                newNumber = Integer.parseInt(String.valueOf(newNumber).replaceAll(button.substring(0, 1), button.substring(3)));
            } else if (button.equals("oct")) {
                newNumber = Integer.parseInt(Integer.toOctalString(newNumber));
            } else if (button.equals("bksp")) {
                if (newNumber < 10) {
                    newNumber = 0;
                } else {
                    newNumber = newNumber / 10;
                }
            } else {
                System.out.println("uh oh");
            }

            if (set.contains(newNumber)) {
                continue;
            }

            if (newNumber >= 10_000) {
                continue;
            }

            set.add(newNumber);
            visited.add(newNumber);
        }
    }
}