import java.util.Scanner;

public class nov15 {
    static boolean ispowerof(int n)
    {
        if(n==0)
        {
            return false;
        }
        
        return (n&(n-1))==0;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(ispowerof(n));
        sc.close();

    }
    
}


