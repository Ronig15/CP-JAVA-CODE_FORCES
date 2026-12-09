package DEC;

import java.util.Scanner;

public class A281_Word_Capitalization {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        str  = str.substring(0, 1).toUpperCase() + str.substring(1);
        System.out.println(str);
    }
}
