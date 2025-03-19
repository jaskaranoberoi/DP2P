import java.util.Scanner;

class F2 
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
            System.out.print("Enter Time Taken: ");
            float TIme_taken = Obj1.nextFloat();

            float Temp = numberofpeers_seed * speed_peer_peer;
            float Temp2 = Temp * TIme_taken;
            float Val = Temp2/size * 100;
            System.out.println(Val);
            System.out.println("Percentage left: " + (100 - Val));
        }
    }
}
