package day24;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        Path inputPath = Path.of("day24", "input.txt");
        List<String> input = Files.readAllLines(inputPath);
        solve(input);
    }

    private static void solve(List<String> input) {
        // TODO: Implement the puzzle solution.
    }
}
