import java.util.*;
class nextdate
{
    public static String fn(int a, int b)
        {
        String month[]={"JANUARY","FEBRUARY","MARCH","APRIL","MAY","JUNE","JULY","AUGUST","SEPTEMBER","OCTOBER","NOVEMBER","DECEMBER"};
        int days[]={31,28,31,30,31,30,31,31,30,31,30,31};
        if(b%4==0 && b%100!=0 && b%400==0)
        {
            days[1]=29;

        }   
        int i;
        for( i=0;i<12;i++)
        {
            if(a>days[i])
                a-=days[i];
            else
                break;
            
        }
        if(a==1 || a==21 || a==31)
        {
            return a + "ST " + month[i] + "," + b;
        }
        else if(a==2 || a==22)
        {
            return a + "ND " + month[i] + "," + b;
        }
        else if(a==3 || a==23)
        {
            return a + "RD " + month[i] + "," + b;
        }
        return a + "TH " + month[i] + "," + b;
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("INPUT:");
        System.out.print("DAY NUMBER:");
        int day=sc.nextInt();
        System.out.print("        YEAR:");
        int year=sc.nextInt();
        System.out.print("        DATE AFTER(N DAYS):");
        int N=sc.nextInt();
        boolean leap=false;
        if((year%4==0 && year%100!=0) || year%400==0)
        {
                leap=true;
            if(day>366 || day<1)
            {
                System.out.println("DAY NUMBER OUT OF RANGE");
                System.exit(0);
            }
        }
        else
        {
            if(day>365 || day<1)
            {
                System.out.println("DAY NUMBER OUT OF RANGE");
                System.exit(0);
            }
        }
        if(N<1 || N>100)
        {
            System.out.println("DATE AFTER(N DAYS) OUT OF RANGE");
            System.exit(0);
        }
        System.out.println("OUTPUT:");
        System.out.println("DATE:"+ fn(day,year));
        if(day+N>365 && !leap)
        {
            year+=1;
            day=(day+N)-365;
        System.out.println("DATE AFTER "+N+" DAYS:"+fn(day,year));
        }
        else if(day+N>366 && leap)
        {
            year+=1;
            day=(day+N)-366;
            System.out.println("DATE AFTER "+N+" DAYS:"+fn(day,year));
        }
        else
         System.out.println("DATE AFTER "+N+" DAYS:"+fn(day+N,year));
        
        sc.close();
    }
}
 




        