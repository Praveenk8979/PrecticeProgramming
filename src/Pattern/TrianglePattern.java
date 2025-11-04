package Pattern;

import java.util.Scanner;

public class TrianglePattern {
    public static void main(String[] args) {
        System.out.println("Enter the number");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();

        for(int i=1;i<=num;i++){
            for(int j=1; j<=num-(num-i+1);j++){
                System.out.print(" ");
            }
            int n=i;
            for(int j=1;j<num-i+1;j++){
                System.out.print(n+" ");
                n++;
            }
            System.out.println();

        }
        for(int i=num-1;i>=1;i--){
            for(int j=1;j<num-(num-i+1);j++){
                System.out.print(" ");
            }
            int n=i;
            for(int j=1;j<=num-i+1;j++){
                System.out.print(n+" ");
            }
            System.out.println();
        }

    }
}
