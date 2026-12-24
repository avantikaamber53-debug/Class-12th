import java.util.*;
 class pangram
    {
         public static void main(String args[])
        {
            Scanner sc=new Scanner(System.in);
            System.out.print("INPUT:");
            String s=sc.nextLine().toLowerCase();
            char l=s.charAt(s.length()-1);
            if(l!='!' && l!='?' && l!='.')
            {
                System.out.println("INVALID INPUT");
             
                System.exit(0);
            }
            int c=0;
            String miss="";
            for(char ch='a';ch<='z';ch++)
            {
                if(s.indexOf(ch)==-1)
                {
                    c++;
                    miss+=ch+" ";
                }
            }
            System.out.print("OUTPUT:");
            if(c==0)
            {
                System.out.println("IT IS A PANGRAM");
            }
            else if(c==1)
            {
                System.out.println("PANGRAMATIC LIPOGRAM");
                System.out.println("MISSING:"+miss);
            }
            else
            {
                System.out.println("NEITHER");
                System.out.println("MISSING:"+miss);
            }
            sc.close();
        }
    }

            


            