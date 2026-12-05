package DEC;


import java.util.Scanner;

public class KosharyII {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int x = sc.nextInt();
            int k = sc.nextInt();
            int min = k + k / 2;
            int max = 3 * k - k / 2;
            if (x >= min && x <= max) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
    }
}
