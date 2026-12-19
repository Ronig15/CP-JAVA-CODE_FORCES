package DEC;

import java.util.Scanner;

public class A136_Presents {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            int p = sc.nextInt();
            arr[p] = i;
        }
        for (int i = 1; i <= n; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
}
