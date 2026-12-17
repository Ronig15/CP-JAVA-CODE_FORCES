package DEC;

import java.util.Scanner;

public class A486_Calculating_Function {
    static void main() {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        if (n % 2 == 0) {
            System.out.println(n / 2);
        } else {
            System.out.println(-(n + 1) / 2);
        }
        sc.close();
    }
}



