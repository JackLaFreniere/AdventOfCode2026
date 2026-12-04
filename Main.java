
import java.io.FileNotFoundException;

import src.Day;
import src.Day1.Day1;
import src.Day2.Day2;
import src.Day3.Day3;
import src.Day4.Day4;
import src.Day5.Day5;
import src.Day6.Day6;
import src.Day7.Day7;
import src.Day8.Day8;
import src.Day9.Day9;
import src.Day10.Day10;
import src.Day11.Day11;
import src.Day12.Day12;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Day[] days = {
            new Day1(),
            new Day2(),
            new Day3(),
            new Day4(),
            new Day5(),
            new Day6(),
            new Day7(),
            new Day8(),
            new Day9(),
            new Day10(),
            new Day11(),
            new Day12(),
        };


        long startTime = System.nanoTime();

        for (Day day : days) {
            day.run();
        }

        long endTime = System.nanoTime();
        long durationNanos = endTime - startTime;

        double durationMillis = durationNanos / 1_000_000.0;
        System.out.printf("Execution time: %.3f ms%n", durationMillis);
    }
}
