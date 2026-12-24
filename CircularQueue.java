import java.util.*;

class CircularQueue
{
    int SIZE;
    int CA[];
    int F = -1, R = -1;

    void pushCQ(int ITEM)
    {
        if ((F == 0 && R == SIZE - 1) || F == R + 1)
            System.out.println("Circular queue is overflow");
        else
        {
            if (F == -1 && R == -1)
            {
                F = 0;
                R = 0;
            }
            else if (R == SIZE - 1)
                R = 0;
            else
                R = R + 1;

            CA[R] = ITEM;
        }
    }

    void popCQ()
    {
        if (F == -1 && R == -1)
            System.out.println("Circular queue is underflow");
        else
        {
            int val = CA[F];
            System.out.println("Deleted element : " + val);

            if (F == R)
            {
                F = -1;
                R = -1;
            }
            else if (F == SIZE - 1)
                F = 0;
            else
                F = F + 1;
        }
    }

    void printCQ()
    {
        if (F == -1 && R == -1)
            System.out.println("Circular queue is empty");
        else
        {
            if (F <= R)
            {
                for (int i = F; i <= R; i++)
                    System.out.print(CA[i] + " ");

                System.out.println();
            }
            else
            {
                for (int i = F; i < SIZE; i++)
                    System.out.print(CA[i] + " ");

                for (int i = 0; i <= R; i++)
                    System.out.print(CA[i] + " ");

                System.out.println();
            }
        }
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        CircularQueue ob = new CircularQueue();

        System.out.print("Enter size of circular queue: ");
        ob.SIZE = sc.nextInt();

        ob.CA = new int[ob.SIZE];

        int ch;

        do
        {
            System.out.println("\n1. Push an element");
            System.out.println("2. Pop an element");
            System.out.println("3. Display elements");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            ch = sc.nextInt();

            switch(ch)
            {
                case 1:
                    System.out.print("Enter element: ");
                    int ITEM = sc.nextInt();
                    ob.pushCQ(ITEM);
                    break;

                case 2:
                    ob.popCQ();
                    break;

                case 3:
                    ob.printCQ();
                    break;

                case 4:
                    System.out.println("Program terminated");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }
        while(ch != 4);
        sc.close();
    }
    
}
