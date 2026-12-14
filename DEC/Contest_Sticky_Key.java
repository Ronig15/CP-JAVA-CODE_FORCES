package DEC;

import java.util.Scanner;

public class Contest_Sticky_Key {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            String s = sc.next();
            int count = 0;
            char prev = s.charAt(0);
            char now ;
            boolean flag = false;
            for(int i = 1;i<=n;i++){
                now = s.charAt(i);
                if(now == prev && flag == false){
                    flag = true;
                    count++;
                }else if(now != prev){
                    prev = now;
                    flag = false;
                }
            }
            System.out.println(count);
        }

    }
}
