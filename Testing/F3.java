import java.util.Scanner;

class F3
{
    public static void main(String[] args)
    {
        Scanner Obj1 = new Scanner(System.in);
        int numberofseeds = 5;
        float[] average = new float[100];
        for(int i=0;i<100;i++)
        {
            average[i] = 0;
        }
        int count = 0;
        int X = 1;
        float sum1 = 0;
        while(X!=0)
        {
            System.out.print("Enter Average values: ");
            average[count] = Obj1.nextFloat();
            count++;
            
            sum1 = 0;
            for(int i=0;i<100;i++)
            {
                sum1 = sum1 + average[i];
            }

            sum1 = sum1/numberofseeds;
            System.out.println("Average: "+sum1);
        }
        float sum = 0;
        for(int i=0;i<count;i++)
        {
            sum = sum + average[i];
        }
        System.out.println("Average: "+sum/numberofseeds);
    }
}
