import java.util.*;

class Sentence
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String s = sc.nextLine();

        char last = s.charAt(s.length()-1);

        if(last!='.' && last!='?' && last!='!')
        {
            System.out.println("INVALID INPUT");
            System.out.println("INCORRECT TERMINATING CHARACTER");
            sc.close();
            return;
        }

        s = s.substring(0,s.length()-1);

        System.out.println("WORD\tCOUNT");

        int i=0;

        while(i<s.length())
        {
            String word="";

            while(i<s.length() && s.charAt(i)!=' ')
            {
                word=word+s.charAt(i);
                i++;
            }

            int v=0,c=0;

            for(int j=0;j<word.length();j++)
            {
                char ch=word.charAt(j);

                if(ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U')
                    v++;
                else
                    c++;
            }

            System.out.print(word+"\t");

            for(int j=1;j<=v;j++)
                System.out.print("V");

            System.out.println();

            System.out.print("\t");

            for(int j=1;j<=c;j++)
                System.out.print("C");

            System.out.println("\n");

            i++;
        }
      
         
           sc.close();


    }
}

