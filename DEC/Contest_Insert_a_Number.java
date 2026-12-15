package DEC;

import java.util.Scanner;

public class Contest_Insert_a_Number {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-->0){
            int n = sc.nextInt();
            int x = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            for (int i = 1; i <= n; i++) {
                long ans = 0;
                for (int pos = 0; pos <= i; pos++) {
                    int max = 0;
                    long sum = 0;
                    for (int j = 0; j <= i; j++) {
                        int val;
                        if (j == pos) {
                            val = x;
                        } else {
                            int idx = j < pos ? j : j - 1;
                            val = a[idx];
                        }
                        max = Math.max(max, val);
                        sum += max;
                    }
                    ans = Math.max(ans, sum);
                }
                System.out.print(ans + " ");
            }
            System.out.println();
        }
    }
}
