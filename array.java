import java.util.*;
public class array
 {
    public  static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("L:");
        int L=sc.nextInt();
        if(L<3 || L>50)
        {
            System.out.print("INVALID ");
            sc.close();
            return;
        }
        int A[]=new int[L];
        System.out.print("Enter elemnets:");
        for(int i=0;i<L;i++)
            A[i]=sc.nextInt();
        System.out.print("Array:");
        for(int i=0;i<L;i++)
        {
            System.out.print(A[i]+" ");
        }
        System.out.print("\nEquilibrium indices:");
        for(int i=0;i<L;i++)
        {
            int sl=0;
            int sr=0;
            if(i!=0 && i!=L-1)
            {
                for(int j=0;j<i;j++)
                {
                    sl=sl+A[j];
                }
                for(int j=i+1;j<L;j++)
                {
                    sr=sr+A[j];
                }
                if(sl==sr)
                {
                    System.out.print(i+" ");
                }
            }
            else if(i==0)
            {
                for(int j=i+1;j<L;j++)
                {
                    sr=sr+A[j];
                }
                if(sl==sr)
                {
                   System.out.print(i+" ");
                }
            }
            else if(i==L-1)
            {
                for(int j=0;j<i;j++)
                {
                    sl=sl+A[j];
                }
                if(sl==sr)
                {
                    
                   System.out.print(i+" ");
                }
             else
            {
                  System.out.println("NIL");
            }
        }
    }
    sc.close();
    }
    
}

