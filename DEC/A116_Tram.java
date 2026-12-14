package DEC;

import java.util.Scanner;

public class A116_Tram {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int [] a = new int[n];
        int [] b = new int[n];
        for(int i = 0;i<n;i++){
            a[i] = sc.nextInt();
            b[i] = sc.nextInt();
        }
        int current = 0;
        int maxi = 0;
        for(int i = 0; i < n; i++) {
            current = current + b[i] - a[i];
            maxi = Math.max(maxi, current);
        }
        System.out.println(maxi);
        sc.close();
    }
}



