package DEC;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class A339_Helpful_Maths {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        String[] arr = str.split("\\+");
        Arrays.sort(arr);
        System.out.println(String.join("+", arr));
        sc.close();
    }
}
