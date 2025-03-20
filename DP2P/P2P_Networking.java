import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class P2P_Networking {

    static void SortArray(float[] Array, int numberofpeers) {
        // Sort in Ascending Order
        for (int i = 0; i < numberofpeers; i++) {
            for (int j = i + 1; j < numberofpeers; j++) {
                if (Array[i] > Array[j]) {
                    float temp = Array[i];
                    Array[i] = Array[j];
                    Array[j] = temp;
                }
            }
        }
    }

    static boolean isDuplicate(float[][] existingData, float[] Process_Completion, int storedSets, int numberofpeers) {
        for (int i = 0; i < storedSets; i++) {
            boolean isSame = true;
            for (int j = 0; j < numberofpeers; j++) {
                if (existingData[i][j] != Process_Completion[j]) {
                    isSame = false;
                    break;
                }
            }
            if (isSame)
                return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of peers: ");
        int numberofpeers = sc.nextInt(); // Example: 5
        System.out.println("Enter the number of seeds: ");
        int numberofseeds = sc.nextInt(); // Example: 50

        int max_size = 2097152; // 2GB
        int max_speed_peers = 2048; // 2048KBps
        int max_speed_seeds = 128; // 128KBps
        int max_seeds_per_peer = max_speed_peers / max_speed_seeds;

        float[] Process_Completion = new float[numberofpeers];
        float[] temp_arr = new float[numberofpeers];

        String fileName = "Test2.csv";

        float[][] existingData = new float[200000][numberofpeers];

        int count = 0;

        boolean exitAllLoops = false;

        try (FileWriter writer = new FileWriter(fileName, true)) {

            for (int i = 0; i < 100; i += 5) {
                for (int j = 0; j < 100; j += 5) {
                    for (int k = 0; k < 100; k += 5) {
                        for (int l = 0; l < 100; l += 5) {
                            for (int m = 0; m < 100; m += 5) {

                                Process_Completion[0] = i;
                                Process_Completion[1] = j;
                                Process_Completion[2] = k;
                                Process_Completion[3] = l;
                                Process_Completion[4] = m;

                                SortArray(Process_Completion, numberofpeers);
                                for (int p = 0; p < numberofpeers; p++) {
                                    Process_Completion[p] = Process_Completion[p]
                                            - Process_Completion[0];
                                }

                                if (isDuplicate(existingData, Process_Completion, count, numberofpeers)) {
                                    continue;
                                }

                                existingData[count][0] = Process_Completion[0];
                                existingData[count][1] = Process_Completion[1];
                                existingData[count][2] = Process_Completion[2];
                                existingData[count][3] = Process_Completion[3];
                                existingData[count][4] = Process_Completion[4];
                                count++;

                                for (float num : Process_Completion) {
                                    
                                    writer.append(String.valueOf((int) num)).append(",");
                                }
                                Unequal_Distribution_Max_Peer_To_Highest_Taking_From_Lowest_5percent_chance_to_give_from_2 obj1 = new Unequal_Distribution_Max_Peer_To_Highest_Taking_From_Lowest_5percent_chance_to_give_from_2();
                                float Avg_Time = obj1.Avg_Time(Process_Completion, numberofpeers,
                                        numberofseeds, max_size, max_speed_peers, max_speed_seeds, max_seeds_per_peer,
                                        temp_arr);

                                if(Avg_Time == -1)
                                {
                                    System.out.println("Invalid Distribution");
                                    for(int x=0;x<numberofpeers;x++)
                                    {
                                        System.out.print(Process_Completion[x]+" ");
                                    }
                                    exitAllLoops = true;
                                    break;
                                }

                                for (float num : temp_arr) {
                                    writer.append(String.valueOf(num)).append(",");
                                }
                                writer.append(String.valueOf(Avg_Time)).append("\n");
                            }
                            if (exitAllLoops) break;
                        }
                        if (exitAllLoops) break;
                    }
                    if (exitAllLoops) break;
                }
                if (exitAllLoops) break;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}