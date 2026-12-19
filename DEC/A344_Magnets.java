package DEC;

import java.util.Scanner;

public class A344_Magnets {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        char prev = ' ';
        while(n-->0){
            String s = sc.next();
            if(prev != s.charAt(1)){
                count++;
            }
            prev = s.charAt(1);
        }
        System.out.println(count);
        sc.close();
    }
}
