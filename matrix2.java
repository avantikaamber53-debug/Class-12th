import java.util.*;
class matrix2
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("INPUT:");
        System.out.print("\tM=");
        int M=sc.nextInt();
        System.out.print("\tN=");
        int N=sc.nextInt();
        int sumodd=0;
        if(M<2 || M>=10 || N<2 || N>=10)
        {
            System.out.print("OUTPUT:");
            System.out.println("\tINVALID INPUT");
            System.exit(0);
        }
        int A[][]=new int[M][N];
        int B[][]=new int[N][M];
        System.out.print("\tEnter Elements In The Matrix:");
        for(int i=0;i<M;i++)    
        {
            /*System.out.print("\t");*/
            for(int j=0;j<N;j++)
            {    
                A[i][j]=sc.nextInt();
                if(A[i][j]%2==1)
                    sumodd+=A[i][j];
            }
        }
        System.out.print("OUTPUT:");
        System.out.println("\tORIGINAL MATRIX:");
        for(int i=0;i<M;i++)
        {
            for(int j=0;j<N;j++)
            {
                System.out.print("\t"+A[i][j]);
            }
            System.out.println();
        }
        System.out.println("\tROTATED MATRIX(270 DEGREES ANTI CLOCKWISE):");
        for(int i=0;i<N;i++)
        {
            for(int j=0;j<M;j++)
            {
                B[i][j]=A[M-1-j][i];
            }
        }
        for(int i=0;i<N;i++)
        {
            for(int j=0;j<M;j++)
            {
                System.out.print("\t"+B[i][j]);
            }
            System.out.println();
        }
        System.out.println("\tSUM OF ODD ELEMENTS:"+sumodd);
        sc.close();
    }

    
    }

