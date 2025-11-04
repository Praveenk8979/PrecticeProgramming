package Recursion;

import java.util.Scanner;

public class SumOfNum {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number :");
        int num=sc.nextInt();

        int sum=sumOfNumber(num);
        System.out.println("Sum of number :"+sum);
    }
    private static int sumOfNumber(int num){
        if(num<1){
            return -1   ;
        }
        if(num==1){
            return num;
        }
        return num+sumOfNumber(num-1);
    }

}
