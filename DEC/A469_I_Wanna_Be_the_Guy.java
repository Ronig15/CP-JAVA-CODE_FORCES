package DEC;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class A469_I_Wanna_Be_the_Guy {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> levels = new HashSet<>();
        for (int player = 0; player < 2; player++) {
            int count = sc.nextInt();
            for (int i = 0; i < count; i++) {
                levels.add(sc.nextInt());
            }
        }
        System.out.println(levels.size() == n ? "I become the guy." : "Oh, my keyboard!");
    }
}
