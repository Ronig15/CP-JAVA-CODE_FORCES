package DEC;

import java.util.HashSet;
import java.util.Scanner;

public class Contest_A_Deletion_Game {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt();
            int[]arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            HashSet<Integer> list = new HashSet<>();
            for(int num : arr){
                list.add(num);
            }

            int count = 0;
            for(int i = 0;i<n;i++){
                for(int j = i;j<n;j++){
                    int sum = arr[i] + arr[j];
                    if(list.contains(sum)) {
                        list.remove(sum);
                        count++;
                    }
                }
            }
            System.out.println(count);
        }
        sc.close();
    }
}
