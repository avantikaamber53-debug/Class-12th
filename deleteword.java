import java.util.*;

class deleteword
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("INPUT: ");
        String s = sc.nextLine();

        char ch = s.charAt(s.length() - 1);

        if(ch != '.' && ch != '?' && ch != '!')
        {
            System.out.println("OUTPUT: INVALID INPUT");
        }
        else
        {
            System.out.print("WORD TO BE DELETED: ");
            String word = sc.nextLine().toUpperCase();

            System.out.print("WORD POSITION IN THE SENTENCE: ");
            int pos = sc.nextInt();

            StringTokenizer st = new StringTokenizer(s);
            String result = "";
            int count = 1;

            while(st.hasMoreTokens())
            {
                String w = st.nextToken();
                String p = "";

                if(!Character.isLetterOrDigit(w.charAt(w.length() - 1)))
                {
                    p = w.substring(w.length() - 1);
                    w = w.substring(0, w.length() - 1);
                }

                if(count != pos)
                {
                    result = result + w + p + " ";
                }
                else
                {
                    result = result + p + " ";
                }

                count++;
            }

            result = result.trim().toUpperCase();

            System.out.println("OUTPUT: " + result);
        }
        sc.close();
    }
}