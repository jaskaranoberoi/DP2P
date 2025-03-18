import java.util.Scanner;

class F4 
{
    public static void main(String[] args)
    {
        Scanner Obj1 = new Scanner(System.in);
        float sum = 0;
        float avg = 0;
        int numberofpeers = 5;
        while(true)
        {
            System.out.print("Enter Average values: ");
            float Temp = Obj1.nextFloat();
            float Times = Obj1.nextFloat();

            sum = sum + Temp * Times;

            avg = sum/numberofpeers;
            System.out.println("Average: "+ avg);

        }   
    }
    
}
