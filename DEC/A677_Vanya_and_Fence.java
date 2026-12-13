package DEC;

import java.util.Scanner;

public class A677_Vanya_and_Fence {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int h = sc.nextInt();
        int width = 0;
        for (int i = 0; i < n; i++) {
            int a = sc.nextInt();
            if (a > h) {
                width += 2;
            } else {
                width += 1;
            }
        }
        sc.close();
    }
}
