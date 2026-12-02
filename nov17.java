import java.util.Scanner;

public class nov17 {
    static boolean isconsecutive(int n)
    {
        if((n&n<<1)!=0)
        {
            return true;
        }
        else
        {
             return false;
        }
    }
    static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(isconsecutive(n));
        sc.close();

    }
    
}
