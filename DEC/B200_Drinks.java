package DEC;

import java.util.Scanner;

public class B200_Drinks {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        double sum = 0;
        for(int i = 0;i<n;i++){
            int p = sc.nextInt();
            sum += (double) p;
        }
        sum = (double) sum / n;
        System.out.println(sum);
        sc.close();
    }
}
