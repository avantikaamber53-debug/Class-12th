import java.util.*;
    class combinations
 {
    static int count = 0;
    static int[] arr;

    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("N:");
        int N = sc.nextInt();
        arr = new int[N];
        solve(1, 0, N);
        System.out.println("Total number of combinations = " + count);
        if (count == 0) 
        {
            System.out.println("No combinations found.");
        }
        sc.close();
    }

    static void solve(int num, int sum, int N) 
    {
        if (num > N) 
            {
            if (sum == 0) 
                {
                for (int i = 0; i < N; i++) 
                    {
                    System.out.print(arr[i] + " ");
                }
                System.out.println();
                count++;
            }
            return;
        }
        arr[num - 1] = num;
        solve(num + 1, sum + num, N);

        arr[num - 1] = -num;
        solve(num + 1, sum - num, N);
    }
}

