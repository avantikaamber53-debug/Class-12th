import java.util.*;
public class cipher {
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Number:");
        int n=sc.nextInt();
        System.out.print("Key:");
        int k=sc.nextInt();
        String num=Integer.toString(n);
        String key=Integer.toString(k);
        if(k<1 || key.length()>num.length())
        {
            System.out.print("INVALID");
            sc.close();
            return;
        }
        for(int i=0;i<key.length();i++)
        {
            char ch=key.charAt(i);
            if(ch<'1' || ch>num.length()+'0')
            {
                System.out.print("INVALID");
                sc.close();
                return;
            }
        }
        String result="";
        int id=1;
        for(int i=0;i<key.length();i++)
        {
            int pos=key.indexOf(Integer.toString(id));
            result=result+num.charAt(pos);
            id++;
        }
        System.out.print("Result: " + result);
        sc.close();
    }
    
}
