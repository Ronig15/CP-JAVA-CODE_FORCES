package DEC;

import java.util.Scanner;

public class A50_Domino_piling {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int M = sc.nextInt();
        int N = sc.nextInt();
        int val = M*N;
        System.out.println(val/2);
        sc.close();
    }
}
