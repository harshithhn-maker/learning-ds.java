import java.util.Scanner;

public class nov6 
{
    static int euclidgcd2(int a,int b)
    {
        while(a!=0 && b!=0)
        {
            if(a>b)
            {
                a=a%b;
            }
            else
            {
                b=b%a;
            }

        }
        if(a!=0)
        {
            return a;
        }
        else
        {
            return b;
        }
    
    }
    public static void main(String args[])
        {
            Scanner sc=new Scanner(System.in);
            int a=sc.nextInt();
            int b=sc.nextInt();
            System.out.println(euclidgcd2(a,b));
            sc.close();
        }
    }