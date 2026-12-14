package DEC;

import java.util.ArrayList;
import java.util.Scanner;

public class Contest_Divisibility_and_XOR {
    static void main() {
            Scanner sc = new Scanner(System.in);
            int t = sc.nextInt();
            while (t-- > 0) {
                int n = sc.nextInt();
                int k = sc.nextInt();
                long target = 1L << n;
                if (k == 1) {
                    System.out.println("YES");
                    System.out.println(1);
                    System.out.println(target);
                    continue;
                }
                if (k == 2) {
                    System.out.println("YES");
                    System.out.println(2);
                    System.out.println("1 " + (target + 1));
                    continue;
                }
                int len = k - 1;
                if ((n - len + 1) % 2 == 0) {
                    len++;
                }
                if (len > n) {
                    System.out.println("NO");
                    continue;
                }
                ArrayList<Long> ans = new ArrayList<>();
                ans.add(1L);
                ans.add(3L);
                for (int i = 2; i < len; i++) {
                    ans.add(ans.get(i - 1) * 2);
                }
                long last = target ^ (1L << (len - 1));
                ans.add(last);
                System.out.println("YES");
                System.out.println(ans.size());
                for (long x : ans) {
                    System.out.print(x + " ");
                }
                System.out.println();
            }
            sc.close();
        }
    }

