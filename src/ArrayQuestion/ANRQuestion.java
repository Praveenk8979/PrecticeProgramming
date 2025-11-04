package ArrayQuestion;

import javax.swing.*;
import java.io.FilterOutputStream;

public class ANRQuestion {
    public static void main(String[] args) {


        //sum of array
//       int[] arr={2,3,4,5,6};
//       int sum=0;
//       for(int k:arr){
//           sum+=k;
//       }
//        System.out.println("Sum of array :"+sum);


        //fibonacci
//        int num = 10;
//        int f = fibonacci(num);
//        System.out.println("Fibonacci :" + f);
//        for (int i = 0; i <= 10; i++) {
//            System.out.println(fibonacci(i));
//        }
//    }
//    private static int fibonacci(int num) {
//        if (num <= 1) {
//            return num;
//        }
//        return fibonacci(num - 1) + fibonacci(num - 2);
//    }

        //Alphabet Pattern
        int num = 5;
        for (int i = 0; i <= num; i++) {
            char ch = 'A';
            for (int j = 1; j <= i; j++) {
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }


        //Deficient
//        int num=12;
//        int sum=0;
//        for(int i=1;i<num;i++){
//            if(num%i==0){
//                System.out.println(i+" ");
//                sum=sum+i;
//            }
//        }
//        System.out.println();
//        System.out.println("Sum "+sum);
//        if(sum<num){
//
//        }
    }
}
