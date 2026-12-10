package DEC;

import java.util.Scanner;

public class A266_Stones_On_The_Table {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();
        String str = sc.next();
        int count = 0;
        for(int i = 1;i<n;i++){
            if(str.charAt(i-1)== str.charAt(i)){
                count++;
            }
        }
        System.out.println(count);
        sc.close();
    }
}
