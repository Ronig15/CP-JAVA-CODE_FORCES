package DEC;

import java.util.Scanner;

public class A231_Team {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int count = 0;

        while(n-- > 0) {
            int p1 = sc.nextInt();
            int p2 = sc.nextInt();
            int p3 = sc.nextInt();

            if(p1 + p2 + p3 >= 2) {
                count++;
            }
        }

        System.out.println(count);
        sc.close();
    }
}
