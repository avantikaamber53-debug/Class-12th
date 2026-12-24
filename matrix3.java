import java.util.*;
public class matrix3 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("INPUT:\tM=");
        int M=sc.nextInt();
        System.out.print("\tN=");
        int N=sc.nextInt();
        if(M<=2 || M>=10 || N<=2 || N>=10 )
        {
            System.out.println("OUTPUT:\tINVALID INPUT");
            System.exit(0);
        }
        int[][] A=new int[M][N];
        int sumc=0;
        for(int i=0;i<M;i++){
            System.out.print("\t");
            for(int j=0;j<N;j++)
                {  
               A[i][j]=sc.nextInt();
               if((i==0 && j==0) || (i==0 && j==N-1) || (i==M-1 && j==0) || (i==M-1 && j==N-1))
                   sumc+=A[i][j];
            }
        }
        System.out.println("OUTPUT:\tORIGINAL MATRIX:");
        for(int i=0;i<M;i++){
            System.out.print("\t");
            for(int j=0;j<N;j++){
                System.out.print(A[i][j]+"\t");
            }
            System.out.println();
        }
        int B[][]=new int[M][N];
    for(int i=0;i<M;i++)
        {
            for(int j=0;j<N;j++)
                    {
                   B[i][j]=A[i][N-1-j];
                }
        }
        System.out.println("\tMIRROR MATRIX:");
        for(int i=0;i<M;i++){
            System.out.print("\t");
            for(int j=0;j<N;j++){
                System.out.print(B[i][j]+"\t");
            }
            System.out.println();
        }
        System.out.println("\tSUM OF CORNER ELEMENTS: " + sumc);
        sc.close();
    }
} 