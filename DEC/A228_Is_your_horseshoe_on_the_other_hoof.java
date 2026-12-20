package DEC;

import java.util.HashSet;
import java.util.Scanner;

public class A228_Is_your_horseshoe_on_the_other_hoof {
    static void main() {
        Scanner sc = new Scanner(System.in);
        HashSet<Integer> set = new HashSet<>();
        for(int i = 0; i < 4; i++){
            set.add(sc.nextInt());
        }
        int ans = 4 - set.size();
        System.out.println(ans);
    }
}
