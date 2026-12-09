import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) throws Exception {
        Path inputPath = Path.of(args.length > 0 ? args[0] : "input.txt");
        List<String> input = Files.readAllLines(inputPath);
        solve(input);
    }

    private static void solve(List<String> input) {
        // TODO: Implement the puzzle solution.
    }
}
