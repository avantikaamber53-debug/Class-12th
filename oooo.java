import java.util.*;

class oooo
{
    public static String fn(int a, int b)
    {
        String month[] = {"JANUARY","FEBRUARY","MARCH","APRIL","MAY","JUNE",
                          "JULY","AUGUST","SEPTEMBER","OCTOBER","NOVEMBER","DECEMBER"};

        int days[] = {31,28,31,30,31,30,31,31,30,31,30,31};

        // Leap year check
        if((b % 4 == 0 && b % 100 != 0) || (b % 400 == 0))
        {
            days[1] = 29;
        }

        int i;
        for(i = 0; i < 12; i++)
        {
            if(a > days[i])
                a = a - days[i];
            else
                break;
        }

        if(a == 1 || a == 21 || a == 31)
            return a + "ST " + month[i] + "," + b;

        else if(a == 2 || a == 22)
            return a + "ND " + month[i] + "," + b;

        else if(a == 3 || a == 23)
            return a + "RD " + month[i] + "," + b;

        else
            return a + "TH " + month[i] + "," + b;
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.print("INPUT:");
        System.out.print("\tDAY NUMBER:");
        int day = sc.nextInt();

        System.out.print("\tYEAR:");
        int year = sc.nextInt();

        System.out.print("\tDATE AFTER(N DAYS):");
        int N = sc.nextInt();

        int totaldays;
         System.out.println("OUTPUT:");

        // Leap year check
        if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))
            totaldays = 366;
        else
            totaldays = 365;

        // Validation
        if(day < 1 || day > totaldays)
        {
            System.out.println("DAY NUMBER OUT OF RANGE");
            System.exit(0);
        }

        if(N < 1 || N > 100)
        {
            System.out.println("DATE AFTER(N DAYS) OUT OF RANGE");
            System.exit(0);
        }
        System.out.println("\tDATE:" + fn(day, year));

        if(day + N > totaldays)
        {
            day = (day + N) - totaldays;
            year = year + 1;

            System.out.println("\tDATE AFTER " + N + " DAYS:" + fn(day, year));
        }
        else
        {
            System.out.println("\tDATE AFTER " + N + " DAYS:" + fn(day + N, year));
        }

        sc.close();
    }
}