import java.util.Scanner;

public class nov5 
{ 
    //what we are doing is lcm x gcd = axb which can be wriiten as lcm = (axb)/gcd
    static int euclidgcd(int a,int b)
    {
        while(a!=b)
        {
            if(a>b)
            {
                a=a-b;
            }
            else
            {
                b=b-a;
            }
        }
    return b;
    }
    static int lcm(int a,int b)
    {
        return(a*b)/euclidgcd(a, b);
    }

    public static void main(String args[])
        {
            Scanner sc=new Scanner(System.in);
            int a=sc.nextInt();
            int b=sc.nextInt();
            System.out.println(lcm(a,b));

            sc.close();
        }
    }