import java.util.*;
class immediate
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("N=");
        int N=sc.nextInt();
        int A[][]=new int[N][N];
        System.out.println("Enter matrix elements:");
        for(int i=0;i<N;i++)
        {
            for(int j=0;j<N;j++)
                A[i][j]=sc.nextInt();
        }
        System.out.println("Matrix of immediate greater neighbour:");
         for(int i=0;i<N;i++)
        {
            for(int j=0;j<N;j++)
            {
                int max=0;

                if(A[i][j]>max)
                    max=A[i][j];

                if(i>0 && A[i-1][j]>max)
                    max=A[i-1][j];

                if(i<N-1 && A[i+1][j]>max)
                    max=A[i+1][j];

                if(j>0 && A[i][j-1]>max)
                    max=A[i][j-1];

                if(j<N-1 && A[i][j+1]>max)
                    max=A[i][j+1];

                System.out.print(max+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}