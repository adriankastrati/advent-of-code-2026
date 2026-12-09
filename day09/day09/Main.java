package day09;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    private char[][] input;
    private int start_x = 0, start_y = 0;

    public static void main() throws Exception {
        Path inputPath = Path.of("day09", "input.txt");
        List<String> input = Files.readAllLines(inputPath);

        Main main = new Main();
        main.input = parseInput(input);
        main.solve();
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

    private static void fillCorner(char[][] input) {
        if(input[0][0] == '#')input[0][0] = 'F';
        input[0][input[0].length - 1] = 'L';
        input[input.length - 1][0] = '7';
        input[input.length - 1][input[0].length - 1] = 'F';
    }

    private void solve() {
        for (int x = 0; x < input.length; x++) {
            for (int y = 0; y < input[x].length; y++) {
            if(input[x][y] == '.') {
                char[] tiles = possibleTiles(input, x, y);
                if(tiles.length == 1) {
                    input[x][y] = tiles[0];
                }
            }
            }
        }
        possibleTiles(input, start_x, start_y);
    }

    private static char [] possibleTiles(char[][] input, int x, int y) {
        if (input.length <= x || x < 0 || input[0].length <= y || y < 0) {
            return new char[0];
        }


        possibleTiles(input, x-1, y);
        possibleTiles(input, x+1, y);
        possibleTiles(input, x, y-1);
        possibleTiles(input, x, y+1);
    }

    private static boolean isL(char[][] input, int x, int y) {
        return input[x][y - 1] == '-' || input[x][y - 1] == 'F';
    }

    private static boolean is7(char[][] input, int x, int y) {
        return (input[x][y-1] != '|' || input[x][y-1] != '7' || input[x][y-1] != 'F') &&
                (input[x - 1][y] != 'J' || input[x - 1][y] == '|' || input[x-1][y] != '7' || input[x-1][y] != 'L' );
    }
}
