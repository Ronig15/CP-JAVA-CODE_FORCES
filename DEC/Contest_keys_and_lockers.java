package DEC;
import java.util.Scanner;
public class Contest_keys_and_lockers {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            int n = sc.nextInt();
            int min = Integer.MAX_VALUE;
            for(int i = 0; i < n; i++) {
                int a = sc.nextInt();
                if(a % 3 != 2) {
                    min = Math.min(min, a);
                }
            }
            if(min == Integer.MAX_VALUE){
                System.out.println(-1);
            }else{
                System.out.println(min);
            }
        }
    }
}
