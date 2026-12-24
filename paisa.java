import java.util.*;

class paisa {
    static String oneTo99(int n) {
        String unit[] = {"", "ONE", "TWO", "THREE", "FOUR", "FIVE", "SIX", "SEVEN", "EIGHT", "NINE", "TEN",
                "ELEVEN", "TWELVE", "THIRTEEN", "FOURTEEN", "FIFTEEN", "SIXTEEN", "SEVENTEEN", "EIGHTEEN", "NINETEEN"};
        String ten[] = {"", "", "TWENTY", "THIRTY", "FORTY", "FIFTY", "SIXTY", "SEVENTY", "EIGHTY", "NINETY"};
        if (n < 20)
            return unit[n];
        else {
            if (n % 10 == 0)
                return ten[n / 10];
            else
                return ten[n / 10] + " " + unit[n % 10];
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter amount : ");
        double amount = sc.nextDouble();

        if (amount < 0 || amount >= 1000000000) {
            System.out.println("Amount either negative or more than nine digits!! Aborting!!!");
            return;
        }

        int rupees = (int) amount;
        int paisa = (int) Math.round((amount - rupees) * 100);

        // Display the numeric amount
        if (paisa < 10)
            System.out.println("Amount = " + rupees + ".0" + paisa);
        else
            System.out.println("Amount = " + rupees + "." + paisa);

        System.out.print("RUPEES ");

        boolean hasRupees = false;   // track whether any non-zero part was printed

        if (rupees / 10000000 > 0) {
            System.out.print(oneTo99(rupees / 10000000) + " CRORE ");
            rupees %= 10000000;
            hasRupees = true;
        }
        if (rupees / 100000 > 0) {
            System.out.print(oneTo99(rupees / 100000) + " LAKH ");
            rupees %= 100000;
            hasRupees = true;
        }
        if (rupees / 1000 > 0) {
            System.out.print(oneTo99(rupees / 1000) + " THOUSAND ");
            rupees %= 1000;
            hasRupees = true;
        }
        if (rupees / 100 > 0) {
            System.out.print(oneTo99(rupees / 100) + " HUNDRED ");
            rupees %= 100;
            hasRupees = true;
        }
        if (rupees > 0) {
            System.out.print(oneTo99(rupees));
            hasRupees = true;
        }

        // Only print ZERO when the whole rupee amount is zero
        if (!hasRupees)
            System.out.print("ZERO");

        System.out.print(" AND ");

        if (paisa == 0)
            System.out.print("ZERO");
        else
            System.out.print(oneTo99(paisa));

        System.out.println(" PAISA ONLY.");
        sc.close();
    }
}
