import java.util.*;

public class anagram 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("INPUT:");
        String N = sc.next().trim();
        System.out.print("OUTPUT:");
        if (N.length()>9) 
        {
            System.out.println("INVALID INPUT");
                    System.exit(0);
        }
       char A[]=new char[N.length()];
        for(int i=0;i<N.length();i++)
        {
            A[i]=N.charAt(i);
        }
        int n = A.length;

        // sort the characters
        for (int i = 0; i < n; i++) 
            {
            for (int j = i + 1; j < n; j++) 
                {
                if (A[i] > A[j]) {
                    char temp = A[i];
                    A[i] = A[j];
                    A[j] = temp;
                }
            }
        }

        int count = 0;
        while (true) {
            // print current permutation
            for (int k = 0; k < n; k++) {
                System.out.print(A[k]);
            }
            System.out.print(" ");
            count++;

            // find next permutation (lexicographic)
            int i = n - 2;
            while (i >= 0 && A[i] >= A[i + 1]) {
                i--;
            }
            if (i < 0) {
                break;
            }

            int j = n - 1;
            while (A[j] <= A[i]) {
                j--;
            }

            // swap
            char temp = A[i];
            A[i] = A[j];
            A[j] = temp;

            // reverse the suffix
            int left = i + 1;
            int right = n - 1;
            while (left < right) {
                temp = A[left];
                A[left] = A[right];
                A[right] = temp;
                left++;
                right--;
            }
        }

        System.out.println();
        System.out.println("Total number of anagrams = " + count);
        sc.close();
    }
}