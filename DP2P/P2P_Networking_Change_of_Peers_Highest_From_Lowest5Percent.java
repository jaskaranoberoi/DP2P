import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class P2P_Networking_Change_of_Peers_Highest_From_Lowest5Percent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter the starting number of peers: ");
        int initialPeers = sc.nextInt();

        System.out.println("Enter the end number of peers: ");
        int maxPeers = sc.nextInt();

        System.out.println("Enter the number of seeds: ");
        int fixedSeeds = sc.nextInt();

        int max_size = 2097152;  // 2GB
        int max_speed_peers = 2048;  // 2048KBps
        int max_speed_seeds = 128;  // 128KBps

        try (FileWriter file = new FileWriter("output_peers_number_Highest_From_Lowest5Percent.csv")) {
            file.write("Peers,Avg_Time\n");

            for (int peers = initialPeers; peers <= maxPeers; peers++) {
                int max_seeds_per_peer = max_speed_peers / max_speed_seeds;
                float[] Process_Completion = new float[peers];

                for (int i = 0; i < peers; i++) {
                    Process_Completion[i] = 0;
                }

                float[] temp_arr = new float[peers];

                Unequal_Distribution_Max_Peer_To_Highest_Taking_From_Lowest_5percent_chance_to_give_from_2 obj = new Unequal_Distribution_Max_Peer_To_Highest_Taking_From_Lowest_5percent_chance_to_give_from_2();
                
                float Avg_Time = obj.Avg_Time(Process_Completion, peers, fixedSeeds, max_size, max_speed_peers, max_speed_seeds, max_seeds_per_peer, temp_arr);
                
                System.out.println("Peers: " + peers + ", Seeds: " + fixedSeeds + ", Avg Time: " + Avg_Time + " seconds");
                
                file.write(peers + "," + Avg_Time + "\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
