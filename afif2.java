import java.util.Scanner;

class afif2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("INPUT: \nN = ");
        int n = sc.nextInt();
        
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        // Ascending order me sort karna (Bubble Sort)
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }

        // Pendulum arrangement logic
        int[] res = new int[n];
        int mid = (n - 1) / 2;
        res[mid] = a[0];

        int l = mid - 1;
        int r = mid + 1;

        for (int i = 1; i < n; i++) {
            if (i % 2 == 1) {
                res[r++] = a[i]; // Next greater element right side
            } else {
                res[l--] = a[i]; // Next element left side
            }
        }

        // Result print karna
        System.out.print("OUTPUT: ");
        for (int i = 0; i < n; i++) {
            System.out.print(res[i] + (i == n - 1 ? "" : " "));
        }
        System.out.println();
        
        sc.close();
    }
}