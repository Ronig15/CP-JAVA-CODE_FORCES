package DEC;

import java.util.HashSet;
import java.util.Scanner;

public class A236_Boy_Girl {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        HashSet<Character> set = new HashSet<>();
        int count = 0;
        for(int i = 0;i<str.length();i++){
            if(! set.contains(str.charAt(i))){
                count++;
                set.add(str.charAt(i));
            }
        }
        if(count%2 == 0){
            System.out.println("CHAT WITH HER!");
        }else {
            System.out.println("IGNORE HIM!");
        }
        sc.close();
    }
}
