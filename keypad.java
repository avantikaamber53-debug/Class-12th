import java.util.*;
class keypad
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("INPUT:");
        String s=sc.nextLine().toUpperCase();
        for(int i=0;i<s.length();i++)
        {
            if(!Character.isLetter(s.charAt(i)))
            {
                System.out.println("OUTPUT: INVALID ENTRY");
                System.exit(0);
            }
        }
        String let[]={"ABC","DEF","GHI","JKL","MNO","PQRS","TUV","WXYZ"};
        int k=0;
        for(int i=0;i<s.length();i++)
        {
            for(int j=0;j<let.length;j++)
            {
                if(let[j].indexOf(s.charAt(i))!=-1)
                {
                    k+=let[j].indexOf(s.charAt(i))+1;
                    break;
                }
            }
        }
        System.out.print("OUTPUT: Number Of Keystrokes:"+k);
        sc.close();
    }
}
