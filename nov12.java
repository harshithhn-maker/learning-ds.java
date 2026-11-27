import java.util.Scanner;

public class nov12
{
    static String dtob(int n)
    {
     String b="";

       while(n>=1)
       {
          int x=n%2;
          n=n/2;
          b=x+b;
        }
        return b;
    }   
    static int btod(String b)
    {
        int result=0;
        int powerof=1;
        for(int i=b.length()-1;i>=0;i--)
        {
            if(b.charAt(i)=='1')
            {
               result=result+powerof;
            }
            powerof=powerof*2;
        }
        return result;
    }

    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        //String b=dtob(n);
        System.out.println(dtob(n));
        String b=dtob(n);
        System.out.println(btod(b));
        sc.close();
    } 
}

