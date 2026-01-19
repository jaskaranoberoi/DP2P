import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;
public class P2P_Networking_Change_of_Seeds_Highest_From_Lowest5Percent
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of peers: ");
        int numberofpeers = sc.nextInt();                        // Number of peers=5
        System.out.println("Enter the number of seeds: ");
        int numberofseeds = sc.nextInt();                        // Number of seeds=50
        int max_size = 2097152;                                  //2GB
        int max_speed_peers = 2048;                              //2048KBps
        int max_speed_seeds = 128;                               //128KBps

        int max_seeds_per_peer = max_speed_peers / max_speed_seeds;
        //System.out.println(max_seeds_per_peer);

        float[] Process_Completion = new float[numberofpeers];

        for (int i = 0; i < numberofpeers; i++) // Set all process completion to zero at the start
        {
            Process_Completion[i] = 0; 
        }

        Process_Completion[0] = 0;
        Process_Completion[1] = 0;
        Process_Completion[2] = 0;
        Process_Completion[3] = 0;
        Process_Completion[4] = 0;
        Process_Completion[5] = 0;
        Process_Completion[6] = 0;
        Process_Completion[7] = 0;

        for (int i = 1; i<numberofpeers; i++) {
            System.out.println("Process " + i + " is at " + Process_Completion[i] + "%");
        }

        float[] temp_arr = new float[numberofpeers];

        try (FileWriter file = new FileWriter("output_seeds_number_Highest_From_Lowest5Percent.csv")) {
            file.write("No_of_Seeds,Value\n"); // CSV Header

            for (int i = 1; i < max_seeds_per_peer * numberofpeers * 2; i++) {
                Unequal_Distribution_Max_Peer_To_Highest_Taking_From_Lowest_5percent_chance_to_give_from_2 obj5 = new Unequal_Distribution_Max_Peer_To_Highest_Taking_From_Lowest_5percent_chance_to_give_from_2();
                float Avg_Time5 = obj5.Avg_Time(Process_Completion,numberofpeers, i, max_size, max_speed_peers, max_speed_seeds,max_seeds_per_peer,temp_arr);
                System.out.println("Average time taken by all peers to download the file: " + Avg_Time5 + " seconds");
                file.write(i + "," + Avg_Time5 + "\n");

                Process_Completion[0] = 0;
                Process_Completion[1] = 5;
                Process_Completion[2] = 10;
                Process_Completion[3] = 15;
                Process_Completion[4] = 20;
                Process_Completion[5] = 25;
                Process_Completion[6] = 30;
                Process_Completion[7] = 35;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        //Fixed_Distribution_Peers obj = new Fixed_Distribution_Peers();
        //float Avg_Time = obj.Avg_Time(Process_Completion,numberofpeers, numberofseeds, max_size, max_speed_peers, max_speed_seeds,max_seeds_per_peer);
        //System.out.println("Average time taken by all peers to download the file: " + Avg_Time + " seconds");

        // Equal_Distribution_Peers obj = new Equal_Distribution_Peers();
        // float Avg_Time = obj.Avg_Time(Process_Completion,numberofpeers, numberofseeds, max_size, max_speed_peers, max_speed_seeds,max_seeds_per_peer,temp_arr);
        // System.out.println("Average time taken by all peers to download the file: " + Avg_Time + " seconds");

        // Process_Completion[0] = 0;
        // Process_Completion[1] = 0;
        // Process_Completion[2] = 0;
        // Process_Completion[3] = 0;
        // Process_Completion[4] = 0;

        // Unequal_Distribution_Max_Peer_To_Highest_Then_Equally_Dividing obj1 = new Unequal_Distribution_Max_Peer_To_Highest_Then_Equally_Dividing();
        // float Avg_Time1 = obj1.Avg_Time(Process_Completion,numberofpeers, numberofseeds, max_size, max_speed_peers, max_speed_seeds,max_seeds_per_peer,temp_arr);
        // System.out.println("Average time taken by all peers to download the file: " + Avg_Time1 + " seconds");
        // System.out.println("Average time taken by all peers to download the file: " + Avg_Time + " seconds");

        // Unequal_Distribution_Max_Peer_To_Highest_Taking_From_Lowest obj2 = new Unequal_Distribution_Max_Peer_To_Highest_Taking_From_Lowest();
        // float Avg_Time2 = obj2.Avg_Time(Process_Completion,numberofpeers, numberofseeds, max_size, max_speed_peers, max_speed_seeds,max_seeds_per_peer,temp_arr);
        // System.out.println("Average time taken by all peers to download the file: " + Avg_Time2 + " seconds");

        // Unequal_Distribution_Max_Peer_To_Highest_Taking_From_Lowest_5percent_chance_to_give_from_2 obj3 = new Unequal_Distribution_Max_Peer_To_Highest_Taking_From_Lowest_5percent_chance_to_give_from_2();
        // float Avg_Time3 = obj3.Avg_Time(Process_Completion,numberofpeers, numberofseeds, max_size, max_speed_peers, max_speed_seeds,max_seeds_per_peer,temp_arr);
        // System.out.println("Average time taken by all peers to download the file: " + Avg_Time3 + " seconds");

        // Unequal_Distribution_Max_Peer_To_Top20percent_Then_Equally_Dividing obj4 = new Unequal_Distribution_Max_Peer_To_Top20percent_Then_Equally_Dividing();
        // float Avg_Time4 = obj4.Avg_Time(Process_Completion,numberofpeers, numberofseeds, max_size, max_speed_peers, max_speed_seeds,max_seeds_per_peer,temp_arr);
        // System.out.println("Average time taken by all peers to download the file: " + Avg_Time4 + " seconds");

        // Unequal_Distribution_Max_Peer_To_Highest_And_Lowest_Then_Equally_Dividing obj5 = new Unequal_Distribution_Max_Peer_To_Highest_And_Lowest_Then_Equally_Dividing();
        // float Avg_Time5 = obj5.Avg_Time(Process_Completion,numberofpeers, numberofseeds, max_size, max_speed_peers, max_speed_seeds,max_seeds_per_peer,temp_arr);
        // System.out.println("Average time taken by all peers to download the file: " + Avg_Time5 + " seconds");

        // Unequal_Distribution_Max_Peer_To_Highest_And_Lowest_Then_Equally_Dividing10percent Obj6 = new Unequal_Distribution_Max_Peer_To_Highest_And_Lowest_Then_Equally_Dividing10percent();
        // float Avg_Time6 = Obj6.Avg_Time(Process_Completion,numberofpeers, numberofseeds, max_size, max_speed_peers, max_speed_seeds,max_seeds_per_peer,temp_arr);
        // System.out.println("Average time taken by all peers to download the file: " + Avg_Time6 + " seconds");
        


    }
}