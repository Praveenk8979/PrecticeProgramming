package Pattern;

import java.util.Scanner;

public class Boxes {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Insert the row!!");
        int row=sc.nextInt();
        System.out.println("Insert the col!!");
        int col=sc.nextInt();
        System.out.println("Insert the box!!");
        int box=sc.nextInt();


//        for (int i = 1; i <= row; i++) {
//            System.out.println("");
//            starBox(row, col);
//            System.out.print("");
//        }

    }

    public static void starBox(int row, int col) {
        for (int i = 1; i <= col; i++) {
            for (int j = 1; j <= row; j++) {

                if (i == 1 || i == col ||j == 1 || j == row  ) {
                    System.out.print("*");
                }
                else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
//public static void starBox(int currentRow, int totalRows, int col, int box) {
//    // Loop through number of boxes to print in the current row
//    for (int b = 1; b <= box; b++) {
//        // Print each column of the box
//        for (int j = 1; j <= col; j++) {
//            if (currentRow == 1 || currentRow == totalRows || j == 1 || j == col) {
//                System.out.print(" *");
//            } else {
//                System.out.print(" ");
//            }
//        }
//        System.out.print("  "); // space between boxes
//    }
        }

    }

