import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class P2P_Networking_Highest_From_Lowest5Percent {

    // Global flag to break out of recursion if needed.
    static boolean exitAllLoops = false;

    // Recursively generate all combinations.
    static void generateCombinations(int level, int numberOfPeers, int step, int max,
            float[] processCompletion, HashSet<String> uniqueData,
            FileWriter writer, int numberOfSeeds, int max_size,
            int max_speed_peers, int max_speed_seeds, int max_seeds_per_peer,
            float[] temp_arr) throws IOException {
        if (exitAllLoops)
            return;

        // Base case: All peers have been assigned a value.
        if (level == numberOfPeers) {
            // Create a copy and sort to normalize the combination.
            float[] sorted = Arrays.copyOf(processCompletion, processCompletion.length);
            Arrays.sort(sorted);
            // Normalize by subtracting the minimum value.
            for (int i = 0; i < sorted.length; i++) {
                sorted[i] -= sorted[0];
            }
            String key = Arrays.toString(sorted);
            if (uniqueData.contains(key)) {
                return; // Skip duplicate combination.
            }
            uniqueData.add(key);

            // Write the normalized combination to the file.
            for (float num : sorted) {
                writer.append(String.valueOf((int) num)).append(",");
            }

            // Use your external class to calculate average time.
            Unequal_Distribution_Max_Peer_To_Highest_Taking_From_Lowest_5percent_chance_to_give_from_2 obj1 = new Unequal_Distribution_Max_Peer_To_Highest_Taking_From_Lowest_5percent_chance_to_give_from_2();
            float avgTime = obj1.Avg_Time(sorted, numberOfPeers, numberOfSeeds, max_size,
                    max_speed_peers, max_speed_seeds, max_seeds_per_peer, temp_arr);
            if (avgTime == -1) {
                System.out.println("Invalid Distribution");
                for (float num : sorted) {
                    System.out.print(num + " ");
                }
                exitAllLoops = true;
                return;
            }
            // Write additional data (temp_arr and avgTime) to the file.
            for (float num : temp_arr) {
                writer.append(String.valueOf(num)).append(",");
            }
            writer.append(String.valueOf(avgTime)).append("\n");
            return;
        }

        // Recursive step: iterate through possible values (0 to max, in steps).
        for (int value = 0; value < max; value += step) {
            processCompletion[level] = value;
            generateCombinations(level + 1, numberOfPeers, step, max, processCompletion, uniqueData,
                    writer, numberOfSeeds, max_size, max_speed_peers, max_speed_seeds,
                    max_seeds_per_peer, temp_arr);
            if (exitAllLoops)
                return;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of peers: ");
        int numberOfPeers = sc.nextInt(); // e.g., 6 or 7 or any number
        System.out.println("Enter the number of seeds: ");
        int numberOfSeeds = sc.nextInt(); // Example: 50

        int max_size = 2097152; // 2GB
        int max_speed_peers = 2048; // 2048 KBps
        int max_speed_seeds = 128; // 128 KBps
        int max_seeds_per_peer = max_speed_peers / max_speed_seeds;

        // Initialize the process completion array.
        float[] processCompletion = new float[numberOfPeers];
        float[] temp_arr = new float[numberOfPeers];

        // Use a HashSet to track unique normalized combinations.
        HashSet<String> uniqueData = new HashSet<>();

        String fileName = "Unequal_HighestFromLowest5Percent.csv";

        try (FileWriter writer = new FileWriter(fileName, true)) {
            // Generate combinations with step=5 and maximum value 100.
            generateCombinations(0, numberOfPeers, 10, 100, processCompletion, uniqueData, writer,
                    numberOfSeeds, max_size, max_speed_peers, max_speed_seeds, max_seeds_per_peer, temp_arr);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}