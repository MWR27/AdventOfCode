import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
public class Day1 {
    public static void main(String[] args) {
        puzzle1();
        puzzle2();
    }

    public static void puzzle1() {
        Path path = Paths.get(System.getProperty("user.dir") + "\\input");
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line = null;
            Map<Integer, Integer> counts = new HashMap<>();
            while ((line = reader.readLine()) != null) {
                int id = Integer.parseInt(line);
                counts.put(id, counts.getOrDefault(id, 0) + 1);
            }

            Integer[] mostCommon = new Integer[3];
            Comparator<Integer> sortByCount = (id1, id2) -> counts.get(id1) - counts.get(id2);
            
            Iterator<Integer> it = counts.keySet().iterator();
            mostCommon[0] = it.next();
            mostCommon[1] = it.next();
            mostCommon[2] = it.next();
            Arrays.sort(mostCommon, sortByCount);

            while (it.hasNext()) {
                int id = it.next();
                if (counts.get(id) > counts.get(mostCommon[0])) {
                    mostCommon[0] = id;
                    Arrays.sort(mostCommon, sortByCount);
                }
            }

            System.out.println("Puzzle 1: " + (mostCommon[0] * mostCommon[1] * mostCommon[2]));
        } catch (IOException x) {
            System.err.format("IOException: %s%n", x);
        }
    }

    public static void puzzle2() {
        Path path = Paths.get(System.getProperty("user.dir") + "\\input");
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line = null;
            Map<Integer, Integer> counts = new HashMap<>();
            while ((line = reader.readLine()) != null) {
                int id = Integer.parseInt(line);
                counts.put(id, counts.getOrDefault(id, 0) + 1);
            }

            Integer[] leastCommon = new Integer[3];
            Comparator<Integer> sortByCount = (id1, id2) -> counts.get(id1) - counts.get(id2);
            
            Iterator<Integer> it = counts.keySet().iterator();
            leastCommon[0] = it.next();
            leastCommon[1] = it.next();
            leastCommon[2] = it.next();
            Arrays.sort(leastCommon, sortByCount);

            while (it.hasNext()) {
                int id = it.next();
                if (counts.get(id) < counts.get(leastCommon[2])) {
                    leastCommon[2] = id;
                    Arrays.sort(leastCommon, sortByCount);
                }
            }

            System.out.println("Puzzle 2: " + (leastCommon[0] * leastCommon[1] * leastCommon[2]));
        } catch (IOException x) {
            System.err.format("IOException: %s%n", x);
        }
    }
}