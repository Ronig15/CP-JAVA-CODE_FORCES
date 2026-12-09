package DEC;

import java.util.Scanner;

public class A263_Beautiful_Matrix {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int [][]matrix = new int[5][5];
        int oneJ = 1;
        int oneI = 1;
        for(int i = 0;i<5;i++){
            for(int j = 0;j<5;j++){
                matrix[i][j] = sc.nextInt();
                if(matrix[i][j] == 1){
                    oneJ = j;
                    oneI = i;
                }
            }
        }
        int count = Math.abs(oneI-2) + Math.abs(oneJ-2);
        System.out.println(count);
        sc.close();
    }
}
