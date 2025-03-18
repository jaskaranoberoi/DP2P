import java.util.Scanner;

class F1
{
    public static void main(String[] args)
    {
        Scanner Obj1 = new Scanner(System.in);
        int numberofpeers = 50;
        int numberofseeds = 5;
        int speed_peer_peer = 128;
        int speed_seed_peer = 2048;
        int size = 2097152;
        while(true)
        {
            System.out.print("Enter number of peers/seed: ");
            int numberofpeers_seed = Obj1.nextInt();
            System.out.print("Enter percentage completed: ");
            float percentage_completed = Obj1.nextFloat();

            float Temp = numberofpeers_seed * speed_peer_peer;
            float Val = percentage_completed/100 * size;
            float Time = Val/Temp;
            System.out.println(Time);
        }

        


    } 
}