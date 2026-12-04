package src.Day3;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

import src.Day;
import src.FileReader;

public class Day3 implements Day {
    @Override 
    public void run() throws FileNotFoundException {
        List<String> lines = FileReader.readFile("src/Day3/final.txt");

        solvePart1(new ArrayList<>(lines));
        solvePart2(new ArrayList<>(lines));
    }

    private static void solvePart1(List<String> lines) {
        char[][] grid = lines.stream().map(String::toCharArray).toArray(char[][]::new);
        int numSquares = 0;
        char treeChar = '#';
        char groundChar = '.';

        for (int y = 0; y < grid.length - 1; y++) {
            for (int x1 = 0; x1 < grid[y].length - 1; x1++) {
                if (grid[y][x1] == groundChar) continue;

                for (int x2 = x1 + 1; x2 < grid[y].length; x2++) {
                    if (grid[y][x2] == treeChar) {
                        int distance = x2 - x1;

                        try {
                            if (grid[y + distance][x1] == treeChar && grid[y + distance][x2] == treeChar) {
                                numSquares++;
                            }
                        } catch (Exception exception) {
                            
                        }
                    }
                }
            }
        }

        System.out.println("Day 3, Part 1 Answer: " + numSquares);
    }

    private static void solvePart2(List<String> lines) {
        char[][] grid = lines.stream().map(String::toCharArray).toArray(char[][]::new);
        int numSquares = 0;
        char treeChar = '#';
        char groundChar = '.';

        for (int y1 = 0; y1 < grid.length - 1; y1++) {
            for (int x1 = 0; x1 < grid[y1].length - 1; x1++) {
                if (grid[y1][x1] == groundChar) continue;

                for (int y2 = y1; y2 < grid.length; y2++) {
                    for (int x2 = x1 + 1; x2 < grid[y2].length; x2++) {
                        if (y2 == y1 && x2 == x1) continue;

                        if (grid[y2][x2] == treeChar) {
                            int xDistance = x2 - x1; //3
                            int yDistance = y2 - y1; //1
    
                            try {
                                if (grid[y2 + xDistance][x2 - yDistance] == treeChar && grid[y1 + xDistance][x1 - yDistance] == treeChar) {
                                    numSquares++;
                                }
                            } catch (Exception exception) {
                                
                            }
                        }
                    }
                }
            }
        }

        System.out.println("Day 3, Part 2 Answer: " + numSquares);
    }
}