package DEC;

import java.util.Scanner;
public class A110_Nearly_Lucky_Number {
    static void main() {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        int count = 0;
        while(n > 0) {
            int digit = (int)(n % 10);
            if(digit == 4 || digit == 7) {
                count++;
            }
            n = n / 10;
        }
        if(count == 4 || count == 7) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
        sc.close();
    }
}
