package DEC;

import java.util.Scanner;

public class A520_Pangram {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next().toLowerCase();
        boolean[] arr = new boolean[26];
        for (int i = 0; i < n; i++) {
            arr[s.charAt(i) - 'a'] = true;
        }
        for (int i = 0; i < 26; i++) {
            if (!arr[i]) {
                System.out.println("NO");
                return;
            }
        }
        System.out.println("YES");
    }
}
