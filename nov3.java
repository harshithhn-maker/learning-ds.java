import java.util.Scanner;

public class nov3 
{
    static int trialing(int n)
    {
     int powerof=5;
     int count=0;
     while(n>=powerof)
     {
        count+=(n/powerof);
        powerof*=5;
     }
     return count;
    }
    public static void main(String args[])
        {
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            System.out.println(trialing(n));
            sc.close();
        }
    
}
