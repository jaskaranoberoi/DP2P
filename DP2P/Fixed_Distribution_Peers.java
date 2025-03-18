class Fixed_Distribution_Peers
{
    int Find_Number_Of_Seeds(int numberofseeds)
    {
        return numberofseeds/4;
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

    int Find_Max_Process_Completion(float[] Process_Completion, int numberofpeers)
    {
        float max = 0;
        int index = -1;
        for (int i = 0; i < numberofpeers; i++)
        {
            if (Process_Completion[i] > max && Process_Completion[i] != 100)
            {
                max = Process_Completion[i];
                index = i;
            }
        }
        if(index==-1)
        {
            for(int i=0;i<numberofpeers;i++)
            {
                if(Process_Completion[i]!=100)
                {
                    index = i;
                    break;
                }
            }
        }
        //Process_Completion[index] = 100;
        return index;
    }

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

    int Add_Process_Completion_To_Other_Three_Peers(float[] Process_Completion, int numberofpeers, float Process_Complete_Percentage, int index)
    {
        if(index+3<=numberofpeers-1)
        {
            Process_Completion[index+1] += Process_Complete_Percentage;
            Process_Completion[index+2] += Process_Complete_Percentage;
            Process_Completion[index+3] += Process_Complete_Percentage;
        }
        else
        {
            if(index+2<=numberofpeers-1)
            {
                Process_Completion[index+1] += Process_Complete_Percentage;
                Process_Completion[index+2] += Process_Complete_Percentage;
            }
            else if(index+1<=numberofpeers-1)
            {
                Process_Completion[index+1] += Process_Complete_Percentage;
            }
        }
        return 0;
    }

    int Add_Time_Taken_To_Other_All_Peers(float[] Total_Time_Taken, int numberofpeers, float Time_Taken, int index)
    {
        for(int i=index+1;i<numberofpeers;i++)
        {
            Total_Time_Taken[i] += Time_Taken;
        }
        return 0;
    }

    int PrintAllArray(float[] Array,int numberofpeers)
    {
        for(int i=0;i<numberofpeers;i++)
        {
            System.out.print(Array[i] + " ");
        }
        System.out.println();
        return 0;
    }

    float CalculatingTimeTaken(float[] Total_Time_Taken,int numberofseeds_per_peer, int max_size, int max_speed_seeds, float Percentage_Completed,int i)
    {
        System.out.println("Max Peer Speed " + max_speed_seeds);
        float Time_Taken = 0;
        float done = ((float)Percentage_Completed/100) * max_size;
        System.out.println("Done: " + done);
        Time_Taken = done / (max_speed_seeds*numberofseeds_per_peer);
        Total_Time_Taken[i] += Time_Taken;
        return Time_Taken;
    }

    float Avg_Time(float[] Process_Completion,int numberofpeers, int numberofseeds, int max_size, int max_speed_peers, int max_speed_seeds,int max_seeds_per_peer,float[] Temp_arr)
    {
        float[] Total_Time_Taken = new float[numberofpeers];

        for(int i=0;i<numberofpeers;i++)
        {
            Total_Time_Taken[i] = 0;
        }

        
        int numberofseeds_per_peer = Find_Number_Of_Seeds(numberofseeds);
        if(numberofseeds_per_peer>max_seeds_per_peer)
        {
            numberofseeds_per_peer = max_seeds_per_peer;
        }
        System.out.println("Number of seeds per peer: " + numberofseeds_per_peer);
        
        
        
        if (numberofpeers<=4 || Number_Of_Incompleted_Peers(Process_Completion, numberofpeers)<=4)
        {
            for(int i=0;i<numberofpeers;i++)
            {
                float Process_Complete_Percentage = Process_Completion[i];
                CalculatingTimeTaken(Total_Time_Taken,numberofseeds_per_peer,max_size,max_speed_seeds,Process_Complete_Percentage,i);
                float Process_Complete_Percentage_Left = 100 - Process_Complete_Percentage;
                CalculatingTimeTaken(Total_Time_Taken, numberofseeds_per_peer, max_size, max_speed_seeds, Process_Complete_Percentage_Left, i);
            } 
        }

        else
        {
            SortArray(Process_Completion, numberofpeers);
            
            for (int i=0; i<numberofpeers; i++) 
            {
                float Process_Complete_Percentage = Process_Completion[i];
                float Time_Taken = CalculatingTimeTaken(Total_Time_Taken, numberofseeds_per_peer, max_size, max_speed_seeds, Process_Complete_Percentage, i);
                System.out.println("Time Taken: " + Time_Taken);
            }

            while(Number_Of_Incompleted_Peers(Process_Completion, numberofpeers)>0)
            {
                PrintAllArray(Process_Completion, numberofpeers);
                PrintAllArray(Total_Time_Taken, numberofpeers);
                int index = Find_Max_Process_Completion(Process_Completion, numberofpeers);
                System.out.println("Index="+index);
                float Process_Complete_Percentage = Process_Completion[index];
                System.out.println("Process Complete Percentage: " + Process_Complete_Percentage);
    
                float Process_Complete_Percentage_Left = 100 - Process_Complete_Percentage;
                float Time_Taken = CalculatingTimeTaken(Total_Time_Taken, numberofseeds_per_peer, max_size, max_speed_seeds, Process_Complete_Percentage_Left, index);
                System.out.println("Time Taken: " + Time_Taken);
                Add_Process_Completion_To_Other_Three_Peers(Process_Completion, numberofpeers, Process_Complete_Percentage_Left, index);
                Add_Time_Taken_To_Other_All_Peers(Total_Time_Taken, numberofpeers, Time_Taken, index);
                Process_Completion[index] = 100;

                PrintAllArray(Process_Completion, numberofpeers);
                PrintAllArray(Total_Time_Taken, numberofpeers);
                System.out.println("-------------------------------------------------");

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
