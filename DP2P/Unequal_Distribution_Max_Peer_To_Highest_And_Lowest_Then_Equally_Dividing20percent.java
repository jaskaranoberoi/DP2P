
class Unequal_Distribution_Max_Peer_To_Highest_And_Lowest_Then_Equally_Dividing20percent
{
    int SortArray(float[] Process_Completion, int numberofpeers)
    {
        for(int i=0;i<numberofpeers;i++)
        {
            for(int j=0;j<numberofpeers-i-1;j++)
            {
                if(Process_Completion[j]<Process_Completion[j+1])
                {
                    float temp = Process_Completion[j];
                    Process_Completion[j] = Process_Completion[j+1];
                    Process_Completion[j+1] = temp;
                }
            }
        }
        return 0;
    }

    boolean Check_If_All_Peers_Entered(int[] Process_Entered, int numberofpeers)
    {
        for(int i=0;i<numberofpeers-1;i++)
        {
            if(Process_Entered[i]==0)
            {
                return true;
            } 
        }
        return false;
    }

    int Find_Max_Process_Completion(float[] Process_Completion, int numberofpeers,int Count)
    {
        float max = 0;
        int index = -1;
        for (int i=Count; i < numberofpeers; i++)
        {
            if (Process_Completion[i] > max && Process_Completion[i] != 100)
            {
                max = Process_Completion[i];
                index = i;
            }
        }
        if(index==-1)
        {
            for(int i=Count;i<numberofpeers;i++)
            {
                if(Process_Completion[i]!=100)
                {
                    index = i;
                    break;
                }
            }
        }
        return index;
    }

    int Max_Completion(float[] Process_Completion, int numberofpeers)
    {
        float max = 0;
        int index = 0;
        for (int i=0; i < numberofpeers; i++)
        {
            if (Process_Completion[i] > max && Process_Completion[i] != 100)
            {
                max = Process_Completion[i];
                index = i;
            }
        }
        return index;
    }

    float CalculatingTimeTaken(float[] Total_Time_Taken,int numberofseeds_per_peer, int max_size, int max_speed_seeds, float Percentage_Completed,int i)
    {
        //System.out.println("Max Peer Speed " + max_speed_seeds);
        float Time_Taken = 0;
        float done = ((float)Percentage_Completed/100) * max_size;
        //System.out.println("Done: " + done);
        if(numberofseeds_per_peer>0)
        {
            Time_Taken = done / (max_speed_seeds*numberofseeds_per_peer);
        }
        else
        {
            Time_Taken = 0;
        }
        Total_Time_Taken[i] += Time_Taken;
        return Time_Taken;
    }


    float CalculatingTimeTaken1(float[] Total_Time_Taken,int numberofseeds_per_peer, int max_size, int max_speed_seeds, float Percentage_Completed,int i)
    {
        //System.out.println("Max Peer Speed " + max_speed_seeds);
        float Time_Taken = 0;
        float done = ((float)Percentage_Completed/100) * max_size;
        //System.out.println("Done: " + done);
        if(numberofseeds_per_peer>0)
        {
            Time_Taken = done / (max_speed_seeds*numberofseeds_per_peer);
        }
        else
        {
            Time_Taken = 0;
        }
        //Total_Time_Taken[i] += Time_Taken;
        return Time_Taken;
    }

    int Count_Number_Of_Ones(int[] Process_Entered, int numberofpeers)
    {
        int count = 0;
        for(int i=0;i<numberofpeers;i++)
        {
            if(Process_Entered[i]==1)
            {
                count++;
            }
        }
        return count;
    }

    float CalculatingUndistributedTime(float[] Process_Completion, int numberofpeers,int numberofseeds, int max_size, int max_speed_seeds, int max_seeds_per_peer,int Count_Number_Of_Ones,float Percentage_Completed,int seeds_assigned)
    {
        float Undistributed_Percentage = 0;
        int Equal_Distribution = numberofseeds/Count_Number_Of_Ones;
        if(numberofseeds/Count_Number_Of_Ones<=0)
        {
            Equal_Distribution = numberofseeds;
        }
        float Time_Taken = Percentage_Completed*max_size/(max_speed_seeds*Equal_Distribution*100);

        System.out.println();
        System.out.println("Time Taken: " + Time_Taken);
        
        Undistributed_Percentage = Time_Taken*max_speed_seeds*seeds_assigned;

        System.out.println("Undistributed Percentage: " + Undistributed_Percentage);
        System.out.println();

        Undistributed_Percentage = (Undistributed_Percentage/max_size)*100;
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

    void selectionSort(float[] a1, float[] a2) {
        int n = a1.length;
    
        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;  
    
            for (int j = i + 1; j < n; j++) {
                if (a1[j] > a1[maxIndex]) {  
                    maxIndex = j;
                }
            }
    
            float temp = a1[i];
            a1[i] = a1[maxIndex];
            a1[maxIndex] = temp;
    
            float temp2 = a2[i];
            a2[i] = a2[maxIndex];
            a2[maxIndex] = temp2;
        }
    }
    

    float Avg_Time(float[] Process_Completion,int numberofpeers, int numberofseeds, int max_size, int max_speed_peers, int max_speed_seeds,int max_seeds_per_peer, float[] Temp_arr)
    {
        float[] Total_Time_Taken = new float[numberofpeers];
        for(int i=0;i<numberofpeers;i++)
        {
            Total_Time_Taken[i] = 0;
        }

        float[] Temp_Process_Completion = new float[numberofpeers];
        for(int i=0;i<numberofpeers;i++)
        {
            Temp_Process_Completion[i] = 0;
        }

        int[] Number_Of_Peers_Peer_Seed_at_Each_Step = new int[numberofpeers];
        for(int i=0;i<numberofpeers;i++)
        {
            Number_Of_Peers_Peer_Seed_at_Each_Step[i] = 0;
        }

        int[] Process_Entered = new int[numberofpeers];
        for(int i=0;i<numberofpeers;i++)
        {
            Process_Entered[i] = 0;
        }

        SortArray(Process_Completion, numberofpeers);
        System.out.println("Sorted Array: ");
        for(int i=0;i<numberofpeers;i++)
        {
            System.out.print(Process_Completion[i] + " ");
        }
        int Count =0;
        while(Check_If_All_Peers_Entered(Process_Entered, numberofpeers))
        {
            SortArray(Temp_Process_Completion, numberofpeers);
            System.out.println("Count: " + Count);
            System.out.println(Process_Completion[Count]);
            int Index = Find_Max_Process_Completion(Process_Completion, numberofpeers,Count);
            float Max_Process_Completion = Process_Completion[Index];
            Process_Entered[Index] = 1;
            int Next_Index = Index+1;
            //Process_Entered[Next_Index] = 1;
            float Max_Process_Completion_2 = Process_Completion[Next_Index];

            float Temp_Max_Process_Completion_2 = Max_Process_Completion_2;
            while(Max_Process_Completion==Max_Process_Completion_2 && Next_Index<numberofpeers-1)
            {
                Process_Entered[Next_Index] = 1;
                Next_Index++;
                Max_Process_Completion_2 = Process_Completion[Next_Index];
                Count++;
            }
            System.out.println("Max Process Completion: " + Max_Process_Completion);
            System.out.println("Max Process Completion 2: " + Max_Process_Completion_2);
            float Temp_Process_Completed_1 = Max_Process_Completion - Max_Process_Completion_2;
            
            if(Max_Process_Completion == Max_Process_Completion_2)
            {
                Process_Entered[Next_Index] = 1;
                Temp_Process_Completed_1 = Max_Process_Completion;
                //Temp_Process_Completion[Index] += Max_Process_Completion;
                Next_Index++;
                Count++;
            }

            int Count_Number_Of_Ones = Count_Number_Of_Ones(Process_Entered, numberofpeers);
            int Count_Number_Of_Ones1 = Count_Number_Of_Ones(Process_Entered, numberofpeers);
            if(max_seeds_per_peer<=(numberofseeds/Count_Number_Of_Ones))
            {
                Temp_Process_Completion[Index] += Max_Process_Completion - Max_Process_Completion_2;
                System.out.println("");
                for(int i=0;i<numberofpeers;i++)
                {
                    System.out.print(Process_Entered[i] + " ");
                }
                System.out.println("");


                int Temp_Number_Of_Seed_Per_Peer = numberofseeds/Count_Number_Of_Ones;
                if(Temp_Number_Of_Seed_Per_Peer>max_seeds_per_peer)
                {
                    Temp_Number_Of_Seed_Per_Peer = max_seeds_per_peer;
                }

                for(int i=0;i<Count_Number_Of_Ones;i++)
                {
                    Number_Of_Peers_Peer_Seed_at_Each_Step[i] = Temp_Number_Of_Seed_Per_Peer;
                }


                float Time_Taken = CalculatingTimeTaken(Total_Time_Taken, Temp_Number_Of_Seed_Per_Peer, max_size, max_speed_seeds, Temp_Process_Completed_1, Index);
                //Total_Time_Taken[Index] += Time_Taken;
                System.out.println("Count"+Count);
                System.out.println("Index"+Index);
                for(int i=Index;i<Count;i++)
                {
                    Temp_Process_Completion[i+1] += Temp_Process_Completed_1;
                    Total_Time_Taken[i+1] += Time_Taken;
                }

                System.out.println("Time Taken: " + Time_Taken);
                for(int i=0;i<Index;i++)
                {
                    Total_Time_Taken[i] += Time_Taken;
                }
                for(int i=0;i<Index;i++)
                {
                    Temp_Process_Completion[i] += Temp_Process_Completed_1;
                }
                System.out.println("Here!!");
                System.out.println("Temp Process Completion: ");
                for(int i=0;i<numberofpeers;i++)
                {
                    System.out.println(Temp_Process_Completion[i]+ " ");
                }

                if(Time_Taken<0 || Max_Process_Completion < 0)
                {
                    return -1;
                }

            }
            else
            {
                System.out.println();
                for(int i=0;i<numberofpeers;i++)
                {
                    System.out.print(Temp_Process_Completion[i] + " ");
                }
                System.out.println();

                int Max_Index = Max_Completion(Temp_Process_Completion, numberofpeers);


                float temp10percent = (float) (Count_Number_Of_Ones * 0.20);
                int val = (int) temp10percent;

                if(temp10percent > val)
                {
                    val = val + 1;
                }
                else
                {
                    val = val;
                }
                System.out.println("Val: " + val);
                int remaining_seeds = numberofseeds;
                for(int i=0;i<val;i++)
                {
                    if(numberofseeds>max_seeds_per_peer && remaining_seeds>max_seeds_per_peer)
                    {
                        Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index+i] = max_seeds_per_peer;
                        remaining_seeds = remaining_seeds - max_seeds_per_peer;
                    }
                    //else if(remaining_seeds > num)
                    else
                    {
                        Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index+i] = remaining_seeds;
                        remaining_seeds = 0;
                    }
                }


                

                //remaining_seeds = numberofseeds-Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index];

                if(Count_Number_Of_Ones>1)
                {
                    for(int i=0;i<val;i++)
                    {

                        if(remaining_seeds>max_seeds_per_peer)
                        {
                            Number_Of_Peers_Peer_Seed_at_Each_Step[Count_Number_Of_Ones-i-1] = max_seeds_per_peer;
                            remaining_seeds = remaining_seeds - max_seeds_per_peer;
                        }
                        else
                        {
                            Number_Of_Peers_Peer_Seed_at_Each_Step[Count_Number_Of_Ones-i-1] = remaining_seeds;
                            remaining_seeds = 0;
                        }
                    }
                }

                //remaining_seeds = remaining_seeds - Number_Of_Peers_Peer_Seed_at_Each_Step[Count_Number_Of_Ones-1];

                
                // System.out.println("");
                // System.out.println("Number of Ones= " + Count_Number_Of_Ones);

                // System.out.println("");
                // System.out.println("Remaining seeds= " + remaining_seeds);

                // System.out.println();
                // System.out.println(remaining_seeds%(Count_Number_Of_Ones-1));

                // System.out.println(((remaining_seeds/(Count_Number_Of_Ones-1))+remaining_seeds%(Count_Number_Of_Ones-1)));

                if(Count_Number_Of_Ones>2*val)
                {
                    if(max_seeds_per_peer>(remaining_seeds/(Count_Number_Of_Ones-2*val)+remaining_seeds%(Count_Number_Of_Ones-2*val)))
                    {
                        Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index+val] = ((remaining_seeds/(Count_Number_Of_Ones-2*val))+remaining_seeds%(Count_Number_Of_Ones-2*val));
                    }
                    else
                    {
                        Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index+val] = max_seeds_per_peer;
                    }
                    for(int i=Max_Index+val+1;i<Count_Number_Of_Ones-val;i++)
                    {
                        if(max_seeds_per_peer>(remaining_seeds/(Count_Number_Of_Ones-2*val)))
                        {
                            Number_Of_Peers_Peer_Seed_at_Each_Step[i] = ((remaining_seeds/(Count_Number_Of_Ones-2*val)));
                        }
                        else
                        {
                            Number_Of_Peers_Peer_Seed_at_Each_Step[i] = max_seeds_per_peer;
                        }
                    }
                }    
                System.out.println("Number of seeds for Peer " + " is ");
                for(int i=0;i<numberofpeers;i++)
                {
                    System.out.print(Number_Of_Peers_Peer_Seed_at_Each_Step[i]+ " ");
                }
                System.out.println("");
                int Eq_Peers_For_Time_Taken = numberofseeds/Count_Number_Of_Ones;
                float[] Extra_temp = new float[numberofpeers];
                float[] Extra_Time = new float[numberofpeers];

                for(int temp_var = 0;temp_var<numberofpeers;temp_var++)
                {
                    Extra_temp[temp_var] = 0;
                    Extra_Time[temp_var] = 0;
                }
                

                float Extra_temp1 = 0;
                float Extra_Time1 = 0;
                int temp_count = 0;

                float Time_Taken = 0;
                for(int i=Max_Index;i<Count_Number_Of_Ones;i++)
                {
                    int Check_Temp = Number_Of_Peers_Peer_Seed_at_Each_Step[i];
                    float Time_Percent = CalculatingTimeTaken1(Total_Time_Taken, Eq_Peers_For_Time_Taken, max_size, max_speed_seeds, Temp_Process_Completed_1, i);
                    float Check_Percent = CalculatingUndistributedTime(Temp_Process_Completion, numberofpeers, numberofseeds, max_size, max_speed_seeds, max_seeds_per_peer, Count_Number_Of_Ones, Temp_Process_Completed_1, Check_Temp);
                    for(int temp_temp=0;temp_temp<numberofpeers;temp_temp++)
                    {
                        if(Extra_temp[temp_temp]!=0)
                        {
                            float extra_time_x = Extra_Time[temp_temp];
                            int extra_peers_x = Number_Of_Peers_Peer_Seed_at_Each_Step[temp_temp];
                            System.out.println("Extra Peers: " + extra_peers_x);

                            int y = Number_Of_Peers_Peer_Seed_at_Each_Step[i];
                            //int x = Number_Of_Peers_Peer_Seed_at_Each_Step[temp_count];
                            extra_peers_x = extra_peers_x/(Count_Number_Of_Ones-temp_count);
                            System.out.println("Temp Count: " + temp_count);
                            System.out.println("Extra Peers: " + extra_peers_x);
                            y = y+extra_peers_x;

                            if(i==temp_count+1)
                            {
                                y = y + extra_peers_x%(Count_Number_Of_Ones-temp_count);
                            }

                            if(y>max_seeds_per_peer)
                            {
                                y = max_seeds_per_peer;
                            }

                            float extra_percentage_x = extra_time_x*max_speed_seeds*y;
                            extra_percentage_x = (extra_percentage_x/max_size)*100;

                            System.out.println("Extra Percentage(Outside if statement): " + extra_percentage_x);
                            System.out.println("Extra Peers(Outside if statement): " + y);
                            System.out.println("Extra Time(Outside if statement): " + extra_time_x);

                            Check_Percent += extra_percentage_x;
                        }
                    }
                    

                    if(Check_Percent + Temp_Process_Completion[i] > 100)
                    {
                        int temp = Number_Of_Peers_Peer_Seed_at_Each_Step[i];
                        Time_Taken = CalculatingTimeTaken(Total_Time_Taken, Eq_Peers_For_Time_Taken, max_size, max_speed_seeds, Temp_Process_Completed_1, i);
                        float Percent_Temp;
                        if(temp_count == 0)
                        {
                            Percent_Temp = CalculatingUndistributedTime(Temp_Process_Completion, numberofpeers, numberofseeds, max_size, max_speed_seeds, max_seeds_per_peer, Count_Number_Of_Ones, Temp_Process_Completed_1, temp);
                        }
                        else
                        {
                            //Total_Time_Taken[i] -= Extra_Time[i];
                            Time_Taken = Time_Taken - Extra_Time[0];
                            Percent_Temp = Time_Taken * max_speed_seeds * temp;
                            Percent_Temp = (Percent_Temp/max_size)*100;
                        }
                        if(temp_count != 0)
                        {
    
                            float extra_time_x = Extra_Time[0];
                            int extra_peers_x = Number_Of_Peers_Peer_Seed_at_Each_Step[0];
                            System.out.println("Extra Peers: " + extra_peers_x);

                            int y = Number_Of_Peers_Peer_Seed_at_Each_Step[i];
                            //int x = Number_Of_Peers_Peer_Seed_at_Each_Step[temp_count];
                            extra_peers_x = extra_peers_x/(Count_Number_Of_Ones-temp_count);
                            System.out.println("Temp Count: " + temp_count);
                            System.out.println("Extra Peers: " + extra_peers_x);
                            y = y+extra_peers_x;

                            if(i==temp_count+1)
                            {
                                y = y + extra_peers_x%(Count_Number_Of_Ones-temp_count);
                            }

                            if(y>max_seeds_per_peer)
                            {
                                y = max_seeds_per_peer;
                            }

                            float extra_percentage_x = extra_time_x*max_speed_seeds*y;
                            extra_percentage_x = (extra_percentage_x/max_size)*100;

                            System.out.println("Extra Percentage(inside if statement): " + extra_percentage_x);
                            System.out.println("Extra Peers(inside if statement): " + y);
                            System.out.println("Extra Time(inside if statement): " + extra_time_x);

                            Percent_Temp += extra_percentage_x;

                            for(int p=1;p<numberofpeers;p++)
                            {
                                if(Extra_Time[p] != 0)
                                {
                                    if(y==max_seeds_per_peer)
                                    {
                                        break;
                                    }
                                    else
                                    {
                                        int kl = Number_Of_Peers_Peer_Seed_at_Each_Step[p];
                                        kl = kl/(Count_Number_Of_Ones-temp_count);
                                        if(y+kl>max_seeds_per_peer)
                                        {
                                            kl = max_seeds_per_peer-y;
                                            y = max_seeds_per_peer;
                                        }
                                        else
                                        {
                                            y = y + kl;
                                        }
                                        float extra_percentage = Extra_Time[p]*max_speed_seeds*kl;
                                        extra_percentage = (extra_percentage/max_size)*100; 
                                        Percent_Temp += extra_percentage;
                                    }
                                }
                            }
                        }

                        System.out.println("Percent_Temp: " + Percent_Temp);
                        System.out.println("Left Iteration: " + i);
                        if (Percent_Temp + Temp_Process_Completion[i] > 100)
                        {
                            Extra_temp1 = Percent_Temp + Temp_Process_Completion[i] - 100; 
                            Percent_Temp = Percent_Temp - Extra_temp1;
                            Extra_Time1 = Extra_temp1*max_size/(max_speed_seeds*max_seeds_per_peer*100);
                            Total_Time_Taken[i] -= Extra_Time1;
                            //Total_Time_Taken[i] -= Extra_Time1; 
                            temp_count = temp_count + 1;
                            Extra_temp[i] = Extra_temp1;
                            Extra_Time[i] = Extra_Time1;
                            System.out.println("Extra Temp: " + Extra_temp1);
                            System.out.println("Extra Time: " + Extra_Time1);
                        }
                        System.out.println("");
                        System.out.println("Percent_Temp: " + Percent_Temp);
                        System.out.println("Temp_Process_Completion: " + Temp_Process_Completion[i]);
                        System.err.println("");

                        Temp_Process_Completion[i] += Percent_Temp;
                        if (Temp_Process_Completion[i] > 99.5)
                        {
                            Temp_Process_Completion[i] = 100;
                        }
                    }
                    else
                    {
                        int temp = Number_Of_Peers_Peer_Seed_at_Each_Step[i];
                        Time_Taken = CalculatingTimeTaken(Total_Time_Taken, Eq_Peers_For_Time_Taken, max_size, max_speed_seeds, Temp_Process_Completed_1, i);
                        float max_extratime = 0;
                        if(Time_Taken==0 && Process_Entered[i]==1)
                        {
                            int y_temp= Number_Of_Peers_Peer_Seed_at_Each_Step[Max_Index];
                            float Time_Taken_temp = CalculatingTimeTaken(Total_Time_Taken, y_temp, max_size, max_speed_seeds, Temp_Process_Completed_1, i);
                        }
                        for(int o=0;o<numberofpeers;o++)
                        {
                            if(Extra_Time[o]>max_extratime)
                            {
                                max_extratime = Extra_Time[o];
                            }
                        }

                        System.out.println("Max Extra Time: " + max_extratime);

                        Time_Taken = Time_Taken - max_extratime;

                        System.out.println("Time Taken: " + Time_Taken);
                        // float Percent_Temp = CalculatingUndistributedTime(Temp_Process_Completion, numberofpeers, numberofseeds, max_size, max_speed_seeds, max_seeds_per_peer, Count_Number_Of_Ones, Temp_Process_Completed_1, temp);

                        float Percent_Temp = Time_Taken * max_speed_seeds * temp;
                        Percent_Temp = (Percent_Temp/max_size)*100;

                        System.out.println("Percent_Temp: " + Percent_Temp);
                        System.out.println("Temp_Process_Completion: " + Temp_Process_Completion[i]);

                        // if (Percent_Temp + Temp_Process_Completion[i] > 100)
                        // {
                        //     Extra_temp1 = Percent_Temp + Temp_Process_Completion[i] - 100; 
                        //     Percent_Temp = Percent_Temp - Extra_temp1;
                        //     Extra_Time1 = Extra_temp1*max_size/(max_speed_seeds*temp*100);
                        //     Total_Time_Taken[i] -= Extra_Time1;
                        // }

                        if(temp_count != 0)
                        {
    
                            float extra_time_x = Extra_Time[0];
                            int extra_peers_x = Number_Of_Peers_Peer_Seed_at_Each_Step[0];
                            System.out.println("Extra Peers: " + extra_peers_x);

                            int y = Number_Of_Peers_Peer_Seed_at_Each_Step[i];
                            //int x = Number_Of_Peers_Peer_Seed_at_Each_Step[temp_count];
                            extra_peers_x = extra_peers_x/(Count_Number_Of_Ones-temp_count);
                            System.out.println("Temp Count: " + temp_count);
                            System.out.println("Extra Peers: " + extra_peers_x);
                            y = y+extra_peers_x;

                            if(i==temp_count+1)
                            {
                                y = y + extra_peers_x%(Count_Number_Of_Ones-temp_count);
                            }

                            if(y>max_seeds_per_peer)
                            {
                                y = max_seeds_per_peer;
                            }

                            float extra_percentage_x = extra_time_x*max_speed_seeds*y;
                            extra_percentage_x = (extra_percentage_x/max_size)*100;

                            System.out.println("Extra Percentage(inside if statement): " + extra_percentage_x);
                            System.out.println("Extra Peers(inside if statement): " + y);
                            System.out.println("Extra Time(inside if statement): " + extra_time_x);

                            Percent_Temp += extra_percentage_x;

                            for(int p=1;p<numberofpeers;p++)
                            {
                                if(Extra_Time[p] != 0)
                                {
                                    if(y==max_seeds_per_peer)
                                    {
                                        break;
                                    }
                                    else
                                    {
                                        int kl = Number_Of_Peers_Peer_Seed_at_Each_Step[p];
                                        kl = kl/(Count_Number_Of_Ones-temp_count);
                                        if(y+kl>max_seeds_per_peer)
                                        {
                                            kl = max_seeds_per_peer-y;
                                            y = max_seeds_per_peer;
                                        }
                                        else
                                        {
                                            y = y + kl;
                                        }
                                        float extra_percentage = Extra_Time[p]*max_speed_seeds*kl;
                                        extra_percentage = (extra_percentage/max_size)*100; 
                                        Percent_Temp += extra_percentage;
                                    }
                                }
                            
                        }
                        
                    }

                    Temp_Process_Completion[i] += Percent_Temp;



                        System.out.println("");
                        System.out.println("Percent_Temp: " + Percent_Temp);
                        System.out.println("Temp_Process_Completion: " + Temp_Process_Completion[i]);
                        System.err.println("");
                    }
                }

                if(Time_Taken<0.0 || Max_Process_Completion < 0)
                {
                    return -1;
                }
            }

            System.out.println("Process  Completion " + " is ");
            for(int i=0;i<numberofpeers;i++)
            {
                System.out.print(Process_Completion[i] + " ");

            }
            System.out.println("");
            
            System.out.println("Number of seeds for Peer " + " is ");
            for(int i=0;i<numberofpeers;i++)
            {
                System.out.print(Number_Of_Peers_Peer_Seed_at_Each_Step[i] + " ");
            }
            System.out.println("");

            System.out.println("Array:" );
            for(int i=0;i<numberofpeers;i++)
            {
                System.out.print(Process_Entered[i] + " ");
            }

            System.out.println("Array:" );
            for(int i=0;i<numberofpeers;i++)
            {
                System.out.print(Temp_Process_Completion[i] + " ");
            }

            System.out.println("Array:" );
            for(int i=0;i<numberofpeers;i++)
            {
                System.out.print(Total_Time_Taken[i] + " ");
            }

            for(int i=0;i<numberofpeers;i++)
            {
                Number_Of_Peers_Peer_Seed_at_Each_Step[i] = 0;
            }

            Count++;
            System.out.println("");
            System.out.println();
            for(int i=0;i<numberofpeers;i++)
            {
                System.out.print(Temp_Process_Completion[i] + " ");
            }
            System.out.println("<---------------------------------------------------------->");

        }
        for(int i=0;i<numberofpeers;i++)
        {
            Process_Completion[i] = Temp_Process_Completion[i];
        }

        while(Number_Of_Incompleted_Peers(Process_Completion, numberofpeers)>0)
        {
            selectionSort(Process_Completion, Total_Time_Taken);
            for(int i=0;i<numberofpeers;i++)
            {
                System.out.print(Process_Completion[i] + " ");
            }
            int count_incomplete_peers = Number_Of_Incompleted_Peers(Process_Completion, numberofpeers);
            int Temp_Number_Of_Seed_Per_Peer = numberofseeds/count_incomplete_peers;
            if(Temp_Number_Of_Seed_Per_Peer>max_seeds_per_peer)
            {
                Temp_Number_Of_Seed_Per_Peer = max_seeds_per_peer;
            }
            int index = Find_Max_Process_Completion(Process_Completion, numberofpeers, 0);
            float Process_Complete_Percentage = Process_Completion[index];
            float Process_Complete_Percentage_Left = 100 - Process_Complete_Percentage;
            // float Time_Taken = CalculatingTimeTaken(Total_Time_Taken, Temp_Number_Of_Seed_Per_Peer, max_size, max_speed_seeds, Process_Complete_Percentage_Left, index);
            float temp10percent = (float) (count_incomplete_peers * 0.20);
            int val = (int) temp10percent;

            if(temp10percent > val)
            {
                val = val + 1;
            }
            else
            {
                val = val;
            }
            System.out.println("Val: " + val);
            int remaining_seeds = numberofseeds;
            for(int i=0;i<val;i++)
            {
                if(numberofseeds>max_seeds_per_peer && remaining_seeds>max_seeds_per_peer)
                {
                    Number_Of_Peers_Peer_Seed_at_Each_Step[index+i] = max_seeds_per_peer;
                    remaining_seeds = remaining_seeds - max_seeds_per_peer;
                }
                //else if(remaining_seeds > num)
                else
                {
                    Number_Of_Peers_Peer_Seed_at_Each_Step[index+i] = remaining_seeds;
                    remaining_seeds = 0;
                }
            }

            if(count_incomplete_peers>1)
            {
                for(int i=0;i<val;i++)
                {

                    if(remaining_seeds>max_seeds_per_peer)
                    {
                        Number_Of_Peers_Peer_Seed_at_Each_Step[numberofpeers-i-1] = max_seeds_per_peer;
                        remaining_seeds = remaining_seeds - max_seeds_per_peer;
                    }
                    else
                    {
                        Number_Of_Peers_Peer_Seed_at_Each_Step[numberofpeers-i-1] = remaining_seeds;
                        remaining_seeds = 0;
                    }
                }
            }

          
            if(count_incomplete_peers>2*val)
            {
                if(max_seeds_per_peer>(remaining_seeds/(count_incomplete_peers-2*val)+remaining_seeds%(count_incomplete_peers-2*val)))
                {
                    Number_Of_Peers_Peer_Seed_at_Each_Step[index+val] = ((remaining_seeds/(count_incomplete_peers-2*val))+remaining_seeds%(count_incomplete_peers-2*val));
                }
                else
                {
                    Number_Of_Peers_Peer_Seed_at_Each_Step[index+val] = max_seeds_per_peer;
                }
                for(int i=index+val+1;i<numberofpeers-val;i++)
                {
                    if(max_seeds_per_peer>(remaining_seeds/(count_incomplete_peers-2*val)))
                    {
                        Number_Of_Peers_Peer_Seed_at_Each_Step[i] = ((remaining_seeds/(count_incomplete_peers-2*val)));
                    }
                    else
                    {
                        Number_Of_Peers_Peer_Seed_at_Each_Step[i] = max_seeds_per_peer;
                    }
                }
            } 

            System.out.println(Number_Of_Peers_Peer_Seed_at_Each_Step[index]);
            //remaining_seeds = remaining_seeds - Number_Of_Peers_Peer_Seed_at_Each_Step[numberofpeers-1];
            System.out.println("Incompplete Peers: " + count_incomplete_peers);
            System.out.println("Remaining Seeds: " + remaining_seeds);
            System.out.println("index"+index);
            //System.out.println(remaining_seeds/(count_incomplete_peers-2));
            // if(count_incomplete_peers-1>1)
            // {
            //     if(max_seeds_per_peer>(remaining_seeds/(count_incomplete_peers-2)+remaining_seeds%(count_incomplete_peers-2)))
            //     {
            //         Number_Of_Peers_Peer_Seed_at_Each_Step[index+1] = ((remaining_seeds/(count_incomplete_peers-2))+remaining_seeds%(count_incomplete_peers-2));
            //     }
            //     else
            //     {
            //         Number_Of_Peers_Peer_Seed_at_Each_Step[index+1] = max_seeds_per_peer;
            //     }
            //     for(int i=index+2;i<numberofpeers-1;i++)
            //     {
            //         if(remaining_seeds/(count_incomplete_peers-1)>max_seeds_per_peer)
            //         {
            //             Number_Of_Peers_Peer_Seed_at_Each_Step[i] = max_seeds_per_peer;
            //         }
            //         else
            //         {
            //             Number_Of_Peers_Peer_Seed_at_Each_Step[i] = remaining_seeds/(count_incomplete_peers-2);
            //         }
            //     }
            // }
            int temp1 = Number_Of_Peers_Peer_Seed_at_Each_Step[index];
            float Time_Taken = CalculatingTimeTaken(Total_Time_Taken, temp1, max_size, max_speed_seeds, Process_Complete_Percentage_Left, index);
            Process_Completion[index] = 100;
            for(int i=index+1;i<numberofpeers;i++)
            {
                int temp = Number_Of_Peers_Peer_Seed_at_Each_Step[i];
                System.out.println("Temp: " + temp);
                float Percent_Temp = Time_Taken*max_speed_seeds*temp;
                Percent_Temp = (Percent_Temp/max_size)*100;
                System.out.println("Percent_Temp: " + Percent_Temp);
                Process_Completion[i] += Percent_Temp;
            }
            // for(int i=index;i<numberofpeers;i++)
            // {
            //     Process_Completion[i] += Process_Complete_Percentage_Left;
            // }
            for(int i=index+1;i<numberofpeers;i++)
            {
                Total_Time_Taken[i] += Time_Taken;            
            }
            System.out.println("Time Taken: " + Time_Taken);
            System.out.println();
            for(int i=0;i<numberofpeers;i++)
            {
                System.out.print(Process_Completion[i] + " ");
            }
            System.out.println();

            System.out.println();
            for(int i=0;i<numberofpeers;i++)
            {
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
        for(int i =0;i<numberofpeers;i++)
        {
            Avg_Time += Total_Time_Taken[i];
        }

        for(int i=0;i<numberofpeers;i++)
        {
            Temp_arr[i] = Total_Time_Taken[i];
        }

        return Avg_Time/numberofpeers;

    }
}