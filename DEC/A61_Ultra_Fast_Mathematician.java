package DEC;
import java.util.Scanner;

public class A61_Ultra_Fast_Mathematician {
    static void main() {
        Scanner sc  = new Scanner(System.in);
        String num1 = sc.next();
        String num2 = sc.next();
        StringBuilder result = new StringBuilder();
        for(int i=0;i<num1.length();i++){
            if(num1.charAt(i)==num2.charAt(i)){
                result.append("0");
            }else{
                result.append("1");
            }
        }
        System.out.println(result);
    }
}
