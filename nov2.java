import java.util.Scanner;
public class nov2
{
     static int count(int n)
        {
            int counter=0;
            while(n>counter)
            {
                n/=10;
                counter++;
            }

            return counter;
        }
        public static void main(String args[])
        {
            Scanner sc=new Scanner(System.in);
            int n=sc.nextInt();
            System.out.println(count(n));
            sc.close();
        }
} 

