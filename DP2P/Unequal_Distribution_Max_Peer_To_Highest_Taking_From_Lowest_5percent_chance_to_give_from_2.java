class Unequal_Distribution_Max_Peer_To_Highest_Taking_From_Lowest_5percent_chance_to_give_from_2 
{
    int SortArray(float[] Process_Completion, int numberofpeers) 
    {
        for (int i = 0; i < numberofpeers; i++) {
            for (int j = 0; j < numberofpeers - i - 1; j++) {
                if (Process_Completion[j] < Process_Completion[j + 1]) {
                    float temp = Process_Completion[j];
                    Process_Completion[j] = Process_Completion[j + 1];
                    Process_Completion[j + 1] = temp;
                }
            }
        }
        return 0;
    }

    boolean Check_If_All_Peers_Entered(int[] Process_Entered, int numberofpeers) {
        for (int i = 0; i < numberofpeers - 1; i++) {
            if (Process_Entered[i] == 0) {
                return true;
            }
        }
        return false;
    }

    int Find_Max_Process_Completion(float[] Process_Completion, int numberofpeers, int Count) {
        float max = 0;
        int index = -1;
        for (int i = Count; i < numberofpeers; i++) {
            if (Process_Completion[i] > max && Process_Completion[i] != 100) {
                max = Process_Completion[i];
                index = i;
            }
        }
        if (index == -1) {
            for (int i = Count; i < numberofpeers; i++) {
                if (Process_Completion[i] != 100) {
                    index = i;
                    break;
                }
            }
        }
        return index;
    }

    int Max_Completion(float[] Process_Completion, int numberofpeers) {
        float max = 0;
        int index = 0;
        for (int i = 0; i < numberofpeers; i++) {
            if (Process_Completion[i] > max && Process_Completion[i] != 100) {
                max = Process_Completion[i];
                index = i;
            }
        }
        return index;
    }

    float CalculatingTimeTaken(float[] Total_Time_Taken, int numberofseeds_per_peer, int max_size, int max_speed_seeds,
            float Percentage_Completed, int i) {
        // System.out.println("Max Peer Speed " + max_speed_seeds);
        float Time_Taken = 0;
        float done = ((float) Percentage_Completed / 100) * max_size;
        // System.out.println("Done: " + done);
        if (numberofseeds_per_peer > 0) {
            Time_Taken = done / (max_speed_seeds * numberofseeds_per_peer);
        } else {
            Time_Taken = 0;
        }
        Total_Time_Taken[i] += Time_Taken;
        return Time_Taken;
    }

    int Count_Number_Of_Ones(int[] Process_Entered, int numberofpeers) {
        int count = 0;
        for (int i = 0; i < numberofpeers; i++) {
            if (Process_Entered[i] == 1) {
                count++;
            }
        }
        return count;
    }

    float CalculatingUndistributedTime(float[] Process_Completion, int numberofpeers, int numberofseeds, int max_size,
            int max_speed_seeds, int max_seeds_per_peer, int Count_Number_Of_Ones, float Percentage_Completed,
            int seeds_assigned) 
    {
        float Undistributed_Percentage = 0;
        int Equal_Distribution = numberofseeds / Count_Number_Of_Ones;
        float Time_Taken = Percentage_Completed * max_size / (max_speed_seeds * Equal_Distribution * 100);

        System.out.println();
        System.out.println("Time Taken: " + Time_Taken);

        Undistributed_Percentage = Time_Taken * max_speed_seeds * seeds_assigned;

        System.out.println("Undistributed Percentage: " + Undistributed_Percentage);
        System.out.println();

        Undistributed_Percentage = (Undistributed_Percentage / max_size) * 100;
        return Undistributed_Percentage;
    }

    int Number_Of_Incompleted_Peers(float[] Process_Completion, int numberofpeers) 
    {
        int count = 0;
        for (int i = 0; i < numberofpeers; i++) 
        {
            if (Process_Completion[i] != 100) 
            {
                count++;
            }
        }
        return count;
    }

    float Avg_Time(float[] Process_Completion, int numberofpeers, int numberofseeds, int max_size, int max_speed_peers,
            int max_speed_seeds, int max_seeds_per_peer, float[] Temp_arr) {
        float[] Total_Time_Taken = new float[numberofpeers];
        for (int i = 0; i < numberofpeers; i++) 
        {
            Total_Time_Taken[i] = 0;
        }

        float[] Temp_Process_Completion = new float[numberofpeers];
        for (int i = 0; i < numberofpeers; i++) 
        {
            Temp_Process_Completion[i] = 0;
        }

        int[] Number_Of_Peers_Peer_Seed_at_Each_Step = new int[numberofpeers];
        for (int i = 0; i < numberofpeers; i++) 
        {
            Number_Of_Peers_Peer_Seed_at_Each_Step[i] = 0;
        }

        int[] Process_Entered = new int[numberofpeers];
        for (int i = 0; i < numberofpeers; i++) 
        {
            Process_Entered[i] = 0;
        }

        SortArray(Process_Completion, numberofpeers);
        System.out.println("Sorted Array: ");
        for (int i = 0; i < numberofpeers; i++) {
            System.out.print(Process_Completion[i] + " ");
        }
        int Count = 0;
        while (Check_If_All_Peers_Entered(Process_Entered, numberofpeers)) 
        {
            System.out.println("Count: " + Count);
            System.out.println(Process_Completion[Count]);
            int Index = Find_Max_Process_Completion(Process_Completion, numberofpeers, Count);
            float Max_Process_Completion = Process_Completion[Index];
            Process_Entered[Index] = 1;
            int Next_Index = Index + 1;
            // Process_Entered[Next_Index] = 1;
            float Max_Process_Completion_2 = Process_Completion[Next_Index];

            float Temp_Max_Process_Completion_2 = Max_Process_Completion_2;
            while (Max_Process_Completion == Max_Process_Completion_2 && Next_Index < numberofpeers - 1) {
                Process_Entered[Next_Index] = 1;
                Next_Index++;
                Max_Process_Completion_2 = Process_Completion[Next_Index];
                Count++;
            }
            System.out.println("Max Process Completion: " + Max_Process_Completion);
            System.out.println("Max Process Completion 2: " + Max_Process_Completion_2);
            float Temp_Process_Completed_1 = Max_Process_Completion - Max_Process_Completion_2;
            if (Max_Process_Completion == Max_Process_Completion_2) {
                Process_Entered[Next_Index] = 1;
                Temp_Process_Completed_1 = Max_Process_Completion;
                // Temp_Process_Completion[Index] += Max_Process_Completion;
                Next_Index++;
                Count++;
            }
            int Count_Number_Of_Ones = Count_Number_Of_Ones(Process_Entered, numberofpeers);
            if (max_seeds_per_peer <= (numberofseeds / Count_Number_Of_Ones)) {

                Temp_Process_Completion[Index] += Max_Process_Completion - Max_Process_Completion_2;
                System.out.println("");
                for (int i = 0; i < numberofpeers; i++) {
                    System.out.print(Process_Entered[i] + " ");
                }
                System.out.println("");

                int Temp_Number_Of_Seed_Per_Peer = numberofseeds / Count_Number_Of_Ones;
                if (Temp_Number_Of_Seed_Per_Peer > max_seeds_per_peer) {
                    Temp_Number_Of_Seed_Per_Peer = max_seeds_per_peer;
                }

                float Time_Taken = CalculatingTimeTaken(Total_Time_Taken, Temp_Number_Of_Seed_Per_Peer, max_size,
                        max_speed_seeds, Temp_Process_Completed_1, Index);
                // Total_Time_Taken[Index] += Time_Taken;
                System.out.println("Count" + Count);
                System.out.println("Index" + Index);
                for (int i = Index; i < Count; i++) {
                    Temp_Process_Completion[i + 1] += Temp_Process_Completed_1;
                    Total_Time_Taken[i + 1] += Time_Taken;
                }

                System.out.println("Time Taken: " + Time_Taken);
                for (int i = 0; i < Index; i++) {
                    Total_Time_Taken[i] += Time_Taken;
                }
                for (int i = 0; i < Index; i++) {
                    Temp_Process_Completion[i] += Temp_Process_Completed_1;
                }
                if(Time_Taken<0.0 || Max_Process_Completion < 0)
                {
                    return -1;
                }
            } else {

                int Max_Index = Max_Completion(Process_Completion, numberofpeers);

                // Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index] = max_seeds_per_peer;
                // int remaining_seeds = numberofseeds-max_seeds_per_peer;

                int Temp_Number_Of_Seed_Per_Peer = numberofseeds / Count_Number_Of_Ones;
                if (Temp_Number_Of_Seed_Per_Peer > max_seeds_per_peer) {
                    Temp_Number_Of_Seed_Per_Peer = max_seeds_per_peer;
                }
                for (int i = Max_Index; i < Count_Number_Of_Ones; i++) {
                    Number_Of_Peers_Peer_Seed_at_Each_Step[i] = Temp_Number_Of_Seed_Per_Peer;
                }
                int temp_1 = Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index];
                Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index] = max_seeds_per_peer;

                System.out.println();
                System.out.println("Checking here::: " + (Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index + 1]
                        + Temp_Number_Of_Seed_Per_Peer % numberofpeers));
                System.out.println();
                if (Max_Index + 1 < numberofpeers) {
                    if (Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index + 1]
                            + Temp_Number_Of_Seed_Per_Peer % numberofpeers > max_seeds_per_peer) {
                        Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index + 1] = max_seeds_per_peer;
                    } else {
                        Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index
                                + 1] = Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index + 1]
                                        + Temp_Number_Of_Seed_Per_Peer % numberofpeers;
                    }
                }
                if (Number_Of_Peers_Peer_Seed_at_Each_Step[Count_Number_Of_Ones - 1]
                        - (max_seeds_per_peer - Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index]) > 0) {
                    Number_Of_Peers_Peer_Seed_at_Each_Step[Count_Number_Of_Ones
                            - 1] = Number_Of_Peers_Peer_Seed_at_Each_Step[Count_Number_Of_Ones - 1]
                                    - (max_seeds_per_peer - temp_1);
                } else {
                    Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index] = Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index]
                            + Number_Of_Peers_Peer_Seed_at_Each_Step[Count_Number_Of_Ones - 1];
                    Number_Of_Peers_Peer_Seed_at_Each_Step[Count_Number_Of_Ones - 1] = 0;
                }
                if (Math.random() < 0.05) { // 5% probability
                    if (Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index + 1] - (max_seeds_per_peer - temp_1) > 0) {
                        Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index
                                + 1] = Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index + 1]
                                        - (max_seeds_per_peer - temp_1);
                        Number_Of_Peers_Peer_Seed_at_Each_Step[Count_Number_Of_Ones
                                - 1] = Number_Of_Peers_Peer_Seed_at_Each_Step[Count_Number_Of_Ones - 1]
                                        + (max_seeds_per_peer - temp_1);
                    } else {
                        Number_Of_Peers_Peer_Seed_at_Each_Step[Count_Number_Of_Ones
                                - 1] = Number_Of_Peers_Peer_Seed_at_Each_Step[Count_Number_Of_Ones - 1]
                                        + Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index + 1];
                        Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index + 1] = 0;
                    }
                }

                System.out.println();
                // System.out.println(Number_Of_Peers_Peer_Seed_at_Each_Step);
                System.out.println();

                // System.out.println("");
                // System.out.println("Number of Ones= " + Count_Number_Of_Ones);

                // System.out.println("");
                // System.out.println("Remaining seeds= " + remaining_seeds);

                // System.out.println();
                // System.out.println(remaining_seeds%(Count_Number_Of_Ones-1));

                // System.out.println(((remaining_seeds/(Count_Number_Of_Ones-1))+remaining_seeds%(Count_Number_Of_Ones-1)));

                // if(Count_Number_Of_Ones>1)
                // {
                // if(max_seeds_per_peer>(remaining_seeds/(Count_Number_Of_Ones-1)+remaining_seeds%(Count_Number_Of_Ones-1)))
                // {
                // Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index+1] =
                // ((remaining_seeds/(Count_Number_Of_Ones-1))+remaining_seeds%(Count_Number_Of_Ones-1));
                // }
                // else
                // {
                // Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index+1] = max_seeds_per_peer;
                // }
                // for(int i=Max_Index+2;i<Count_Number_Of_Ones;i++)
                // {
                // Number_Of_Peers_Peer_Seed_at_Each_Step[i] =
                // remaining_seeds/(Count_Number_Of_Ones-1);
                // }
                // }
                System.out.println("Number of seeds for Peer " + " is ");
                for (int i = 0; i < numberofpeers; i++) {
                    System.out.print(Number_Of_Peers_Peer_Seed_at_Each_Step[i] + " ");
                }
                System.out.println("");
                int Eq_Peers_For_Time_Taken = numberofseeds / Count_Number_Of_Ones;
                float Time_Taken = 0;
                for (int i = 0; i < Count_Number_Of_Ones; i++) {
                    int temp = Number_Of_Peers_Peer_Seed_at_Each_Step[i];
                    System.out.println("Temp: " + temp);
                    Time_Taken = CalculatingTimeTaken(Total_Time_Taken, Eq_Peers_For_Time_Taken, max_size, max_speed_seeds,
                            Temp_Process_Completed_1, i);
                    // System.out.println("");
                    float Percent_Temp = CalculatingUndistributedTime(Temp_Process_Completion, numberofpeers,
                            numberofseeds, max_size, max_speed_seeds, max_seeds_per_peer, Count_Number_Of_Ones,
                            Temp_Process_Completed_1, temp);
                    System.out.println("Percent Temp: " + Percent_Temp);
                    Temp_Process_Completion[i] += Percent_Temp;
                }

                if(Time_Taken<0.0 || Max_Process_Completion < 0)
                {
                    return -1;
                }
            }

            System.out.println("Process  Completion " + " is ");
            for (int i = 0; i < numberofpeers; i++) {
                System.out.print(Process_Completion[i] + " ");

            }
            System.out.println("");

            System.out.println("Number of seeds for Peer " + " is ");
            for (int i = 0; i < numberofpeers; i++) {
                System.out.print(Number_Of_Peers_Peer_Seed_at_Each_Step[i] + " ");
            }
            System.out.println("");

            System.out.println("Array:");
            for (int i = 0; i < numberofpeers; i++) {
                System.out.print(Process_Entered[i] + " ");
            }

            System.out.println("Array:");
            for (int i = 0; i < numberofpeers; i++) {
                System.out.print(Temp_Process_Completion[i] + " ");
            }

            System.out.println("Array:");
            for (int i = 0; i < numberofpeers; i++) {
                System.out.print(Total_Time_Taken[i] + " ");
            }

            for (int i = 0; i < numberofpeers; i++) {
                Number_Of_Peers_Peer_Seed_at_Each_Step[i] = 0;
            }

            Count++;
            System.out.println("");
            System.out.println("<---------------------------------------------------------->");

        }
        for (int i = 0; i < numberofpeers; i++) {
            Process_Completion[i] = Temp_Process_Completion[i];
        }

        while (Number_Of_Incompleted_Peers(Process_Completion, numberofpeers) > 0) {
            int count_incomplete_peers = Number_Of_Incompleted_Peers(Process_Completion, numberofpeers);
            int Temp_Number_Of_Seed_Per_Peer = numberofseeds / count_incomplete_peers;
            if (Temp_Number_Of_Seed_Per_Peer > max_seeds_per_peer) {
                Temp_Number_Of_Seed_Per_Peer = max_seeds_per_peer;
            }
            int index = Find_Max_Process_Completion(Process_Completion, numberofpeers, 0);
            float Process_Complete_Percentage = Process_Completion[index];
            float Process_Complete_Percentage_Left = 100 - Process_Complete_Percentage;
            // float Time_Taken = CalculatingTimeTaken(Total_Time_Taken,
            // Temp_Number_Of_Seed_Per_Peer, max_size, max_speed_seeds,
            // Process_Complete_Percentage_Left, index);
            // Number_Of_Peers_Peer_Seed_at_Each_Step[index] = max_seeds_per_peer;
            // int remaining_seeds = numberofseeds-max_seeds_per_peer;
            // if(count_incomplete_peers>1)
            // {
            // if(max_seeds_per_peer>(remaining_seeds/(count_incomplete_peers-1)+remaining_seeds%(count_incomplete_peers-1)))
            // {
            // Number_Of_Peers_Peer_Seed_at_Each_Step[index+1] =
            // ((remaining_seeds/(count_incomplete_peers-1))+remaining_seeds%(count_incomplete_peers-1));
            // }
            // else
            // {
            // Number_Of_Peers_Peer_Seed_at_Each_Step[index+1] = max_seeds_per_peer;
            // }
            // for(int i=index+2;i<count_incomplete_peers;i++)
            // {
            // Number_Of_Peers_Peer_Seed_at_Each_Step[i] =
            // remaining_seeds/(count_incomplete_peers-1);
            // }
            // }
            System.out.println("Incomplered Peers: " + count_incomplete_peers);
            int Eq = numberofseeds / count_incomplete_peers;
            if (Eq > max_seeds_per_peer) {
                Eq = max_seeds_per_peer;
            }
            for (int i = index; i < numberofpeers; i++) {
                Number_Of_Peers_Peer_Seed_at_Each_Step[i] = Eq;
            }

            int temp_1 = Number_Of_Peers_Peer_Seed_at_Each_Step[index];
            Number_Of_Peers_Peer_Seed_at_Each_Step[index] = max_seeds_per_peer;
            if (index + 1 < numberofpeers) {
                if (Number_Of_Peers_Peer_Seed_at_Each_Step[index + 1]
                        + Temp_Number_Of_Seed_Per_Peer % numberofpeers > max_seeds_per_peer) {
                    Number_Of_Peers_Peer_Seed_at_Each_Step[index + 1] = max_seeds_per_peer;
                } else {
                    Number_Of_Peers_Peer_Seed_at_Each_Step[index
                            + 1] = Number_Of_Peers_Peer_Seed_at_Each_Step[index + 1]
                                    + Temp_Number_Of_Seed_Per_Peer % numberofpeers;
                }
            }
            // Number_Of_Peers_Peer_Seed_at_Each_Step[index+1] =
            // Number_Of_Peers_Peer_Seed_at_Each_Step[index+1] +
            // Temp_Number_Of_Seed_Per_Peer%numberofpeers;

            if (temp_1 != max_seeds_per_peer) {
                if (Number_Of_Peers_Peer_Seed_at_Each_Step[numberofpeers - 1]
                        - (max_seeds_per_peer - Number_Of_Peers_Peer_Seed_at_Each_Step[index]) > 0) {
                    Number_Of_Peers_Peer_Seed_at_Each_Step[numberofpeers
                            - 1] = Number_Of_Peers_Peer_Seed_at_Each_Step[numberofpeers - 1]
                                    - (max_seeds_per_peer - temp_1);
                } else {
                    Number_Of_Peers_Peer_Seed_at_Each_Step[index] = Number_Of_Peers_Peer_Seed_at_Each_Step[index]
                            + Number_Of_Peers_Peer_Seed_at_Each_Step[numberofpeers - 1];
                    Number_Of_Peers_Peer_Seed_at_Each_Step[numberofpeers - 1] = 0;
                }
            }

            if (Math.random() < 0.05) { // 5% probability
                if (index > (numberofpeers - 1)) {
                    if (Number_Of_Peers_Peer_Seed_at_Each_Step[index + 1] - (max_seeds_per_peer - temp_1) > 0) {
                        Number_Of_Peers_Peer_Seed_at_Each_Step[index
                                + 1] = Number_Of_Peers_Peer_Seed_at_Each_Step[index + 1]
                                        - (max_seeds_per_peer - temp_1);
                        Number_Of_Peers_Peer_Seed_at_Each_Step[numberofpeers
                                - 1] = Number_Of_Peers_Peer_Seed_at_Each_Step[numberofpeers - 1]
                                        + (max_seeds_per_peer - temp_1);
                    } else {
                        Number_Of_Peers_Peer_Seed_at_Each_Step[numberofpeers
                                - 1] = Number_Of_Peers_Peer_Seed_at_Each_Step[numberofpeers - 1]
                                        + Number_Of_Peers_Peer_Seed_at_Each_Step[index + 1];
                        Number_Of_Peers_Peer_Seed_at_Each_Step[index + 1] = 0;
                    }
                }

            }

            int temp1 = Number_Of_Peers_Peer_Seed_at_Each_Step[index];
            float Time_Taken = CalculatingTimeTaken(Total_Time_Taken, temp1, max_size, max_speed_seeds,
                    Process_Complete_Percentage_Left, index);
            Process_Completion[index] = 100;
            for (int i = index + 1; i < numberofpeers; i++) {
                int temp = Number_Of_Peers_Peer_Seed_at_Each_Step[i];
                System.out.println("Temp: " + temp);
                float Percent_Temp = Time_Taken * max_speed_seeds * temp;
                Percent_Temp = (Percent_Temp / max_size) * 100;
                System.out.println("Percent Temp: " + Percent_Temp);
                Process_Completion[i] += Percent_Temp;
            }
            // for(int i=index;i<numberofpeers;i++)
            // {
            // Process_Completion[i] += Process_Complete_Percentage_Left;
            // }
            for (int i = index + 1; i < numberofpeers; i++) {
                Total_Time_Taken[i] += Time_Taken;
            }
            System.out.println("Time Taken: " + Time_Taken);
            System.out.println();
            for (int i = 0; i < numberofpeers; i++) {
                System.out.print(Process_Completion[i] + " ");
            }
            System.out.println();

            System.out.println();
            for (int i = 0; i < numberofpeers; i++) {
                System.out.print(Total_Time_Taken[i] + " ");
            }
            System.out.println();
            System.out.println("-------------------------------------------------");


            if(Time_Taken<0 || Process_Complete_Percentage < 0)
            {
                return -1;
            }
        }

        float Avg_Time = 0;
        for (int i = 0; i < numberofpeers; i++) {
            Avg_Time += Total_Time_Taken[i];
        }

        for (int i = 0; i < numberofpeers; i++) {
            Temp_arr[i] = Total_Time_Taken[i];
        }

        return Avg_Time / numberofpeers;

    }
}