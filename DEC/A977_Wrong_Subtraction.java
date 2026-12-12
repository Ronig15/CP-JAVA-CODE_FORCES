package DEC;

import java.util.Scanner;

public class A977_Wrong_Subtraction {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        while(k-->0){
            if(n <= 9) {
                n--;
            }else{
                if(n%10 != 0){
                    n--;
                }else{
                    n /=10;
                }
            }
        }
        System.out.println(n);
        sc.close();
    }
}

/* how to decrease a number by 1;
if number > 10
if(last digit != 0 ----- (-1)
if(last digit == 0 ----- ( /10)
*/
