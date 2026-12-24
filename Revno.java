import java.util.*;
public class Revno
{
    int num;
    Revno(int n)
    {
        num=n;
    }
   int reverse(int nn)
    {
        int t=num;
        while(t>0)
        {
            int d=t%10;
            t=t/10;
            nn=nn*10+d;
            reverse(t);
        }
        return nn;
    }
    
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();
        Revno r=new Revno(n);
        int rev=r.reverse(0);
        System.out.println("Reverse of "+n+" is "+rev);
        sc.close();
    }
}
