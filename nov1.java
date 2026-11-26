import java.util.Scanner;

class nov1
    {
        static int fact(int n)
        {
            int r=1;
            for(int i=1;i<=n;i++)
                {
                    r*=i;
                }
            return r;
        }
        public static void main(String args[])
        {
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            System.out.println(fact(n));
            sc.close();
        }
    }
        