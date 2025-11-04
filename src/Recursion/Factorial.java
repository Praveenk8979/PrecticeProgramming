package Recursion;

import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
       Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number :");
        int num=sc.nextInt();
        int fact=fact(num);
        System.out.println("Fatorial "+num+" is :"+fact(num));
    }

    private static int fact(int num) {
       /* if(num<0){
            return -1;
        }
        if(num==0 ||num==1){
            return 1;
        }*/

        if(num<=1){
            return num;
        }
        return num*fact(num-1);

    }
}
