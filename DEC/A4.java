package DEC;

import java.util.Scanner;

public class A4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int w = sc.nextInt();
        if(w == 2){
            System.out.println("NO");
        }
        else if(w % 2==0){
            System.out.println("YES");
        }else{
            System.out.println("NO");
        }
        sc.close();
    }
}
