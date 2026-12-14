package DEC;

import java.util.HashSet;
import java.util.Scanner;

public class A271_Beautiful_Year {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int y = sc.nextInt();
        for(int i = y+1;i<9013;i++){
            HashSet<Integer> list = new HashSet<>();
            int num = i;
            while(num>0){
                int digit = num %10;
                list.add(digit);
                num/=10;
            }
            if(list.size() == 4){
                System.out.println(i);
                break;
            }
        }
        sc.close();

    }
}
