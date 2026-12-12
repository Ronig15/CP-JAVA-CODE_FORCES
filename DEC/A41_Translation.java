package DEC;

import java.util.Scanner;

public class A41_Translation {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();
        StringBuilder rev = new StringBuilder();
        for(int i = s.length()-1; i >= 0; i--) {
            rev.append(s.charAt(i));
        }
        if(rev.toString().equals(t)){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
        sc.close();
    }
}
