//=============================== CODE FORCES - 1A ===============================//
//Approach - Celling Function
package DEC;
import java.util.Scanner;

public class A1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long m = sc.nextLong();
        long a = sc.nextLong();
        long row = (n + a - 1) / a;
        long col = (m + a - 1) / a;
        System.out.println(row * col);
    }
}
