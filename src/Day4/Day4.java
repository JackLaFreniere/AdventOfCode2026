package src.Day4;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

import src.Day;
import src.FileReader;

public class Day4 implements Day {
    @Override 
    public void run() throws FileNotFoundException {
        List<String> lines = FileReader.readFile("src/Day4/final.txt");

        solvePart1(new ArrayList<>(lines));
        solvePart2(new ArrayList<>(lines));
    }

    private static void solvePart1(List<String> lines) {
        char[][] grid = lines.stream().map(String::toCharArray).toArray(char[][]::new);

        int instructions = 0;
        for (char[] code : grid) {
            for (int i = 1; i <= code.length; i++) {
                char[] sig = new char[i];

                int index = 0;
                boolean invalid = false;
                for (char c : code) {
                    if (c == '?') {
                        index += 1;
                        continue;
                    }

                    if (sig[index % i] == 0) {
                        sig[index % i] = c;
                    } 
                    
                    if (c != sig[index % i]) {
                        invalid = true;
                        break;
                    }

                    index += 1;
                }

                if (!invalid) {
                    instructions += i;
                    break;
                }
            }
        }

        System.out.println("Day 4, Part 1 Answer: " + instructions);
    }

    private static void solvePart2(List<String> lines) {
        char[] code = String.join("", lines).toCharArray();

        int instructions = 0;
        for (int i = 1; i <= code.length; i++) {
            char[] sig = new char[i];

            int index = 0;
            boolean invalid = false;
            for (char c : code) {
                if (c == '?') {
                    index += 1;
                    continue;
                }

                if (sig[index % i] == 0) {
                    sig[index % i] = c;
                } 
                
                if (c != sig[index % i]) {
                    invalid = true;
                    break;
                }

                index += 1;
            }

            if (!invalid) {
                instructions = i;
                break;
            }
        }

        System.out.println("Day 4, Part 2 Answer: " + instructions);
    }
}