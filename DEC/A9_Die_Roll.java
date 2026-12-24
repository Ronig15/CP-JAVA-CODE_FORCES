package DEC;

import java.util.Scanner;

public class A9_Die_Roll {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int y = sc.nextInt();
        int w = sc.nextInt();
        int a = 7 - Math.max(y, w);
        int b = 6;
        int g = gcd(a, b);
        System.out.println((a / g) + "/" + (b / g));
    }
    static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}