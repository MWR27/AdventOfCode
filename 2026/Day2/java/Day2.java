import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Day2 {
    public static void main(String[] args) {
        puzzle1();
        puzzle2();
    }

    public static void puzzle1() {
        Path path = Paths.get(System.getProperty("user.dir") + "\\input");
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            int pos = toPos('r');
            int totalDistance = 0;
            int waypoint = -1;
            while ((waypoint = reader.read()) != -1) {
                if (waypoint == '\n') {
                    continue;
                }
                int waypointPos = toPos((char) waypoint);
                if (pos == waypointPos) {
                    totalDistance += 6;
                } else {
                    totalDistance += (waypointPos - pos + 6) % 6;
                    pos = waypointPos;                    
                }                
            }
            System.out.println("Puzzle 1: " + totalDistance);
        } catch (IOException x) {
            System.err.format("IOException: %s%n", x);
        }
    }

    public static void puzzle2() {

    }

    private static int toPos(char waypoint) {
        switch (waypoint) {
            case 'r': return 0;
            case 'o': return 1;
            case 'y': return 2;
            case 'g': return 3;
            case 'b': return 4;
            case 'v': return 5;
        }
        return -1;
    }
}