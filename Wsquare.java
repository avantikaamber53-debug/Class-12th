import java.util.*;

class Wsquare
{
    static int isPrime(int n)
    {
        if(n < 2)
            return 0;

        for(int i = 2; i < n; i++)
        {
            if(n % i == 0)
                return 0;
        }

        return 1;
    }

    static int wondrous(int a[][], int n)
    {
        int sq = n * n;
        int f = 1;

        // Check that 1 to N^2 occur exactly once
        for(int num = 1; num <= sq; num++)
        {
            int count = 0;

            for(int i = 0; i < n; i++)
            {
                for(int j = 0; j < n; j++)
                {
                    if(a[i][j] == num)
                        count++;
                }
            }

            if(count != 1)
                f = 0;
        }

        int sum = n * (sq + 1) / 2;

        // Check row sums
        for(int i = 0; i < n; i++)
        {
            int rsum = 0;

            for(int j = 0; j < n; j++)
            {
                rsum = rsum + a[i][j];
            }

            if(rsum != sum)
                f = 0;
        }

        // Check column sums
        for(int j = 0; j < n; j++)
        {
            int csum = 0;

            for(int i = 0; i < n; i++)
            {
                csum = csum + a[i][j];
            }

            if(csum != sum)
                f = 0;
        }

        return f;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        int a[][] = new int[n][n];

        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }

        if(wondrous(a, n) == 1)
            System.out.println("YES IT REPRESENTS A WONDROUS SQUARE.");
        else
            System.out.println("NOT A WONDROUS SQUARE");

        System.out.println("PRIME\tROW INDEX\tCOLUMN INDEX");

        // Print each different prime only once
        for(int i = 0; i < n; i++)
        {
            for(int j = 0; j < n; j++)
            {
                if(isPrime(a[i][j]) == 1)
                {
                    int found = 0;

                    // Search only the elements before a[i][j]
                    for(int x = 0; x < n; x++)
                    {
                        for(int y = 0; y < n; y++)
                        {
                            if(x < i || (x == i && y < j))
                            {
                                if(a[x][y] == a[i][j])
                                    found = 1;
                            }
                        }
                    }

                    if(found == 0)
                    {
                        System.out.println(a[i][j] + "\t" + i + "\t" + j);
                    }
                }
            }
        }
    }
}