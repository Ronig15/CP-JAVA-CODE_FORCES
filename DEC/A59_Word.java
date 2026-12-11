package DEC;

import java.util.Scanner;

public class A59_Word {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        int countUp = 0;
        for(int i = 0;i<s.length();i++){
            if(Character.isUpperCase(s.charAt(i))){
                countUp++;
            }
        }

        if(countUp > s.length() / 2) {
            System.out.println(s.toUpperCase());
        } else {
            System.out.println(s.toLowerCase());
        }
    }
}
