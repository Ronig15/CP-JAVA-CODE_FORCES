package DEC;

import java.util.Scanner;

public class A1328_Divisibility_Problem {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int a = sc.nextInt();
            int b = sc.nextInt();
            int ans = a%b;
            if(ans == 0){
                System.out.println(0);
            }else{
                System.out.println(b - ans);
            }
        }
        sc.close();
    }
}
