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
        Path path = Paths.get(System.getProperty("user.dir") + "\\input");
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            int waypoint = -1;
            int[] counts = new int[6];
            while ((waypoint = reader.read()) != -1) {
                if (waypoint == '\n') {
                    continue;
                }
                counts[toPos((char) waypoint)]++;
            }

            int pos = toPos('r');
            int totalDistance = 0;
            boolean running = true;
            while (running) {
                int farthestPos = pos;
                for (int i = 0; i < 6 && counts[farthestPos] == 0; i++) {
                    farthestPos = (farthestPos + 5) % 6;
                }
                if (counts[farthestPos] == 0) {
                    break;
                }
                totalDistance += distance(pos, farthestPos);
                counts[farthestPos]--;
                pos = farthestPos;
                totalDistance += counts[pos] * 6;
                counts[pos] = 0;
            }
            System.out.println("Puzzle 2: " + totalDistance);
        } catch (IOException x) {
            System.err.format("IOException: %s%n", x);
        }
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

    private static int distance(int pos1, int pos2) {
        return pos1 == pos2 ? 6 : (pos2 - pos1 + 6) % 6;
    }
}