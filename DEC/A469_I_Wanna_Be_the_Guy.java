//package DEC;
//
//import java.util.Scanner;
//
//public class A469_I_Wanna_Be_the_Guy {
//    static void main() {
//        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int p = sc.nextInt();
//        int q = sc.nextInt();
//        boolean[] arr = new boolean[n+1];
//
//        for(int i = 0;i<p;i++){
//            int x = sc.nextInt();
//            arr[i] = true;
//        }
//        for(int i = 0;i<q;i++){
//            int y = sc.nextInt();
//            arr[i] = true;
//        }
//        for(int i = 0;i<n;i++){
//            if(arr[i] == false){
//                System.out.println("Oh, my keyboard!");
//                return;
//            }
//        }
//        System.out.println("I become the guy.");
//        sc.close();
//    }
//}
