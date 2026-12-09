package DEC;

import java.util.Locale;
import java.util.Scanner;

public class A112_Petya_And_Strings {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        String s2 = sc.next();
        s1 = s1.toLowerCase();
        s2 = s2.toLowerCase();
        if(s1.compareTo(s2) < 0) {
            System.out.println(-1);
        } else if (s2.compareTo(s1) < 0) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }
        sc.close();
    }
}
