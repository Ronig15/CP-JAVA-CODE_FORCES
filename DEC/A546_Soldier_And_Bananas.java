package DEC;

import java.util.Scanner;

public class A546_Soldier_And_Bananas {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int k = sc.nextInt();
        int n = sc.nextInt();
        int w = sc.nextInt();
        int price = 0;
        while(w>0){
            price += w * k;
            w--;
        }
        if(price <= n){
            System.out.println(0);
        }else{
            System.out.println(price - n);
        }
        sc.close();
    }
}
