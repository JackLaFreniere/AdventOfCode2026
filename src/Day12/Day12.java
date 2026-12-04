package src.Day12;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

import src.Day;
import src.FileReader;

public class Day12 implements Day {
    @Override 
    public void run() throws FileNotFoundException {
        List<String> lines = FileReader.readFile("src/Day12/test.txt");

        solvePart1(new ArrayList<>(lines));
        solvePart2(new ArrayList<>(lines));
    }

    private static void solvePart1(List<String> lines) {
        

        // System.out.println("Day 12, Part 1 Answer: " + );
    }

    private static void solvePart2(List<String> lines) {


        // System.out.println("Day 12, Part 2 Answer: " + );
    }
}