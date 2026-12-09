package day09;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main() throws Exception {
        Path inputPath = Path.of("day09", "input.txt");
        List<String> input = Files.readAllLines(inputPath);
        solve(parseInput(input));
    }

    private static char[][] parseInput(List<String> input) {
        if (input.isEmpty()) {
            return new char[0][];
        }

        int width = input.get(0).length();
        char[][] matrix = new char[input.size()][width];
        for (int row = 0; row < input.size(); row++) {
            matrix[row] = input.get(row).toCharArray();
        }
        return matrix;
    }

    private static void solve(char[][] input) {
        // TODO: Implement the puzzle solution.
        System.out.println("Hello day 9!");
    }
}
