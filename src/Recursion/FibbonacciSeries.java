package Recursion;

import java.util.Scanner;

public class FibbonacciSeries {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number :");
        int num=sc.nextInt();
        int f=fibonacci(num);
        System.out.println("Fibonacci series :"+f);
        for(int i=0;i<=10;i++){
            System.out.println(fibonacci(i));
        }
    }

    private static int fibonacci(int num) {
        if(num<=1){
            return num;
        }
        return fibonacci(num-1)+fibonacci(num-2);
    }

    // private static int fibonacci(int num) {
//        if(num ==0){
//            return num;
//        }
//        if(num==1){
//            return 1;
//        }

    //}

}
