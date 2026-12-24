import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class Day3 {
    public static void main(String[] args) throws IOException {
        puzzle1();
        puzzle2();
    }

    public static void puzzle1() throws IOException {
        Path path = Paths.get(System.getProperty("user.dir") + "\\input");
        char[][] map = to2DArray(path);
        int numSquares = 0;
        for (int row = 0; row < map.length - 1; row++) {
            List<Integer> indices = new ArrayList<>();
            for (int col = 0; col < map[0].length; col++) {
                if (map[row][col] == '#') {
                    for (int i = indices.size() - 1; i >= 0; i--) {
                        int bottomRow = row + (col - indices.get(i));
                        if (bottomRow >= map.length) {
                            break;
                        }
                        if (map[bottomRow][col] == '#' && map[bottomRow][indices.get(i)] == '#') {
                            numSquares++;
                        }
                    }
                    indices.add(col);
                }
            }
        }
        System.out.println("Puzzle 1: " + numSquares);
    }

    public static void puzzle2() throws IOException {
        Path path = Paths.get(System.getProperty("user.dir") + "\\input");
        char[][] map = to2DArray(path);
        int numSquares = 0;
        List<List<Integer>> corners = new ArrayList<>();
        corners.add(null); // placeholder since we don't really need to track row 0
        for (int row = 1; row < map.length; row++) {
            List<Integer> rowOfCorners = new ArrayList<>();
            corners.add(rowOfCorners);
            for (int col = 0; col < map[0].length; col++) {
                if (map[row][col] == '#') {
                    for (int i = row; i >= 1; i--) {
                        List<Integer> rowICorners = corners.get(i);
                        for (int bottomLeftCol : rowICorners) {
                            if (bottomLeftCol >= col) {
                                break;
                            }
                            int delX = col - bottomLeftCol;
                            int delY = row - i;
                            int topLeftCol = bottomLeftCol + delY;
                            int topRightCol = col + delY;
                            if (i >= delX &&
                                bottomLeftCol + delY < map[0].length &&
                                map[i - delX][topLeftCol] == '#' &&
                                row >= delX &&
                                topRightCol < map[0].length &&
                                map[row - delX][topRightCol] == '#'
                            ) {
                                numSquares++;
                            }
                        }
                    }
                    rowOfCorners.add(col);
                }
            }
        }
        System.out.println("Puzzle 2: " + numSquares);
    }

    private static char[][] to2DArray(Path path) throws IOException {
        BufferedReader reader = Files.newBufferedReader(path);
        int nCols = reader.readLine().length();
        int nRows = 1;
        while (reader.readLine() != null) {
            nRows++;
        }
        char[][] arr = new char[nRows][nCols];
        reader.close();

        reader = Files.newBufferedReader(path);
        for (int row = 0; row < nRows; row++) {
            String line = reader.readLine();
            for (int col = 0; col < nCols; col++) {
                arr[row][col] = line.charAt(col);
            }
        }
        reader.close();
        return arr;
    }
}