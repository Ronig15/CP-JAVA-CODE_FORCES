package DEC;

import java.util.Scanner;

public class B266_Queue_At_The_School {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int t = sc.nextInt();
        char[] s = sc.next().toCharArray();
        while (t-- > 0) {
            for (int i = 0; i < n - 1; i++) {
                if (s[i] == 'B' && s[i + 1] == 'G') {
                    s[i] = 'G';
                    s[i + 1] = 'B';
                    i++;
                }
            }
        }
        System.out.println(new String(s));
    }
}
