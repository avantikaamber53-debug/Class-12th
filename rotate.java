import java.util.*;
class rotate 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("N=");
        int N=sc.nextInt();
        System.out.print("M=");
        int M=sc.nextInt();
        int[][] A=new int[N][M];
        for(int i=0;i<N;i++)
        {
            for(int j=0;j<M;j++)
            {
                A[i][j]=sc.nextInt();
            }
        }
        System.out.print("ENTER COLUMN NUMBER:");
        int a=sc.nextInt();
        System.out.print("ENTER THE ROTATIONS TIMES");
        int p=sc.nextInt();
        if(p>0)
        {
            for(int i=0;i<N;i++)
                {
                    for(int j=0;j<M;j++)
                    {
                        
                        if(j==a)
                        {
                            int t=A[i][j];
                            A[i][j]=A[(i+p)%N][j];
                            A[(i+p)-N][j]=t;
                        }
                    }

            }
        }
        else if(p<0)
        {
            for(int i=0;i<N;i++)
                {
                    for(int j=0;j<M;j++)
                    {
                        
                        if(j==a)
                        {
                            int t=A[i][j];
                            A[i][j]=A[(i+p+N)%N][j];
                            A[(i+p+N)%N][j]=t;
                        }
                    }

            }
        }
            System.out.println("THE MATRIX AFTER ROTATION");
            for(int i=0;i<N;i++)
            {
                for(int j=0;j<M;j++)
                {
                    System.out.print(A[i][j]+" ");
                }
                System.out.println();
            }
        

    }

    
}
