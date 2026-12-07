package src.Day7;

import java.io.FileNotFoundException;
import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import src.Day;
import src.FileReader;

public class Day7 implements Day {
    @Override 
    public void run() throws FileNotFoundException {
        List<String> lines = FileReader.readFile("src/Day7/final.txt");

        solvePart1(new ArrayList<>(lines));
        solvePart2(new ArrayList<>(lines));
    }

    private static void solvePart1(List<String> lines) {
        List<String[]> instructions = lines.stream().map(s -> s.split(" ")).toList();
        Map<String, int[]> coordinates = new HashMap<>();
        ArrayDeque<String[]> queue = new ArrayDeque<>(instructions);

        while (!coordinates.containsKey("SHOVEL")) {
            String[] instruction = queue.pop();

            if (instruction[2].equals("at")) {
                coordinates.put(instruction[0], Arrays.stream(instruction[3].split(",")).mapToInt(Integer::parseInt).toArray());
            } else if (instruction[3].equals("from") && coordinates.containsKey(instruction[4])) {
                int[] coordinate = coordinates.get(instruction[4]);
                int[] coordinateDifference = Arrays.stream(instruction[2].split(",")).mapToInt(Integer::parseInt).toArray();
                coordinates.put(instruction[0], new int[] {coordinate[0] + coordinateDifference[0], coordinate[1] + coordinateDifference[1]});
            } else if (instruction[2].equals("between") && coordinates.containsKey(instruction[3]) && coordinates.containsKey(instruction[5])) {
                int[] coord1 = coordinates.get(instruction[3]);
                int[] coord2 = coordinates.get(instruction[5]);
                coordinates.put(instruction[0], new int[] {(coord1[0] + coord2[0]) / 2, (coord1[1] + coord2[1]) / 2});
            } else {
                queue.add(instruction);
            }
        }

        int[] coords = coordinates.get("SHOVEL");
        System.out.println("Day 7, Part 1 Answer: " + coords[0] + "," + coords[1]);
    }

    private static void solvePart2(List<String> lines) {
        // List<String[]> instructions = lines.stream().map(s -> s.split(" ")).toList();
        // Map<String, Integer> varIndex = new HashMap<>();
        // List<String> filterTerms = List.of("is", "between", "from", "and", "at");
        // int index = 0;
        // for (String[] instruction : instructions) {
        //     for (String chunk : instruction) {
        //         if (!filterTerms.contains(chunk) && chunk.indexOf(",") == -1 && !varIndex.containsKey(chunk)) {
        //             varIndex.put(chunk, index++);
        //         }
        //     }
        // }

        // int numTerms = varIndex.size();
        // List<double[]> rows = getLines(instructions, numTerms, varIndex, 0);
        // List<double[]> cols = getLines(instructions, numTerms, varIndex, 1);

        // double[] rowAns = solve(rows, numTerms);
        // double[] colAns = solve(cols, numTerms);
        // int targetIndex = varIndex.get("X");
        
        // System.out.println("Day 7, Part 2 Answer: " + Math.round(rowAns[targetIndex]) + "," + Math.round(colAns[targetIndex]));
    }

    // private static List<double[]> getLines(List<String[]> instructions, int numTerms, Map<String, Integer> varIndex, int coordinate) {
    //     List<double[]> rows = new ArrayList<>();
    //     for (String[] instruction : instructions) {
    //         double[] row = new double[numTerms + 1];

    //         if (instruction[2].equals("at")) {
    //             row[varIndex.get(instruction[0])] = 1;
    //             row[numTerms] = Double.parseDouble(instruction[3].split(",")[coordinate]);
    //         } else if (instruction[3].equals("from")) {
    //             row[varIndex.get(instruction[0])] = 1;
    //             row[varIndex.get(instruction[4])] = -1;
    //             row[numTerms] = Double.parseDouble(instruction[2].split(",")[coordinate]);
    //         } else {
    //             row[varIndex.get(instruction[0])] = 2;
    //             row[varIndex.get(instruction[3])] = -1;
    //             row[varIndex.get(instruction[5])] = -1;
    //             row[numTerms] = 0;
    //         }

    //         rows.add(row);
    //     }

    //     return rows;
    // }

    // private static double[] solve(List<double[]> rows, int numVars) {
    //     int m = rows.size();
    //     double[][] mat = rows.toArray(new double[m][]);
    //     int pivotRow = 0;

    //     for (int col = 0; col < numVars && pivotRow < m; col++) {
    //         // 1. Partial pivoting: find row with largest absolute value in this column
    //         int bestRow = pivotRow;
    //         for (int r = pivotRow + 1; r < m; r++) {
    //             if (Math.abs(mat[r][col]) > Math.abs(mat[bestRow][col])) {
    //                 bestRow = r;
    //             }
    //         }
    //         if (Math.abs(mat[bestRow][col]) < 1e-9) continue; // Free/unconstrained column

    //         double[] temp = mat[pivotRow];
    //         mat[pivotRow] = mat[bestRow];
    //         mat[bestRow] = temp;

    //         // 2. Normalize pivot row so leading coefficient is 1
    //         double pivotVal = mat[pivotRow][col];
    //         for (int c = col; c <= numVars; c++) {
    //             mat[pivotRow][c] /= pivotVal;
    //         }

    //         // 3. Eliminate this column from all other rows (above and below)
    //         for (int r = 0; r < m; r++) {
    //             if (r == pivotRow) continue;
    //             double factor = mat[r][col];
    //             if (Math.abs(factor) < 1e-9) continue;
    //             for (int c = col; c <= numVars; c++) {
    //                 mat[r][c] -= factor * mat[pivotRow][c];
    //             }
    //         }
    //         pivotRow++;
    //     }

    //     // 4. Read out solutions where a row has a single 1 in column `col`
    //     double[] ans = new double[numVars];
    //     for (int r = 0; r < pivotRow; r++) {
    //         for (int col = 0; col < numVars; col++) {
    //             if (Math.abs(mat[r][col] - 1.0) < 1e-9) {
    //                 ans[col] = mat[r][numVars];
    //                 break;
    //             }
    //         }
    //     }
    //     return ans;
    // }
}