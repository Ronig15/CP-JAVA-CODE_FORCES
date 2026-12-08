package DEC;

import java.util.Scanner;

public class A282_Bit {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        while (n-- > 0) {
            String s = sc.next();
            if (s.contains("+")) {
                count++;
            } else {
                count--;
            }
        }
        System.out.println(count);
    }
}
