
package DEC;

import java.util.Scanner;

public class Contest_Banana_Boxes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n+1];
            for(int i = 1; i <= n; i++) {
                int x = sc.nextInt();
                arr[x] = i;
            }
            long distance = 0;
            int current = 1;
            for(int i = n; i >= 1; i--) {
                distance += Math.abs(current - arr[i]);
                current = arr[i];
            }
            System.out.println(distance);
        }
        sc.close();
    }
}
