package DEC;

import java.util.Scanner;

public class A1030_In_Search_Of_An_Easy_Problem {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        boolean flag = false;
        for(int i = 0;i<n;i++){
            arr[i] = sc.nextInt();
            if(arr[i] == 1){
                System.out.println("HARD");
                flag = true;
                break;

            }
        }
        if(flag == false){
            System.out.println("EASY");
        }
        sc.close();
    }
}
