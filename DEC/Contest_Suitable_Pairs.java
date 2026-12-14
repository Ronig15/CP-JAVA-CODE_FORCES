package DEC;

import java.util.HashMap;
import java.util.Scanner;

public class Contest_Suitable_Pairs {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }
            HashMap<Integer, Integer> last = new HashMap<>();
            HashMap<Integer, Integer> freq = new HashMap<>();
            int left = 0;
            int leftEligible = 0;
            long ans = 0;
            for (int j = 0; j < n; j++) {
                if (j > 0) {
                    int idx = j - 1;
                    int val = a[idx];
                    if (last.containsKey(val)) {
                        left = Math.max(left, last.get(val) + 1);
                    }
                    last.put(val, idx);
                    freq.put(val, freq.getOrDefault(val, 0) + 1);
                    int threshold = Math.max(0, left - 1);
                    while (leftEligible < threshold) {
                        int x = a[leftEligible];
                        freq.put(x, freq.get(x) - 1);
                        if (freq.get(x) == 0) {
                            freq.remove(x);
                        }
                        leftEligible++;
                    }
                }
                ans += freq.getOrDefault(a[j], 0);
            }
            System.out.println(ans);
        }
        sc.close();
    }
}
