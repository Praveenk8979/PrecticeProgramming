package Pattern;

import java.util.Scanner;

public class Patternn {
    public static void main(String[] args) {
        System.out.println("Enter the number");
        Scanner sc=new Scanner(System.in);
        int num=sc.nextInt();



  //++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

        //10000
        //02000
        //00300
        //00040
        //00005
//        for(int i=1;i<=num;i++){
//            for(int j=1;j<=num;j++){
//                if(i==j){
//                    System.out.print(i+"");
//                }else {
//                    System.out.print("0");
//                }
//
//            }
//            System.out.println();
//        }

//+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

        //half pyramid
//        char ch='A';
//        for(int i=1;i<=num;i++){
//            for(int j=1;j<=i;j++){
//                System.out.print(i+" ");
//            }
//            ch++;
//            System.out.println();
//        }


//+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

        //Half diamond
//        int st=1;
//        for(int i=1;i<2*num;i++){
//            for(int j=1;j<=st;j++){
//                System.out.print("*");
//            }
//            System.out.println();
//            if(i<num){
//                st++;
//            }else {
//                st--;
//            }
//        }

//++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

        //diamond pattern
//       int st=1;
//       int sp=num-1;
//       for(int i=1;i<=2*num;i++){
//           for(int j=1;j<=sp;j++){
//               System.out.print(" ");
//           }
//           for(int j=1;j<=st;j++){
//               System.out.print("*");
//           }
//           if(i<num){
//               st+=2;
//               sp--;
//           }else{
//               st-=2;
//               sp++;
//           }
//           System.out.println();
//       }

//+++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++++

//        1 2 3 4 5 6 7
//        1 2 3 4 5 6
//        1 2 3 4 5
//        1 2 3 4
//        1 2 3
//        1 2
//        1
//        1 2
//        1 2 3
//        1 2 3 4
//        1 2 3 4 5
//        1 2 3 4 5 6
//        1 2 3 4 5 6 7

//        int st=num;
//        for(int i=1;i<2*num;i++){
//            for( int j=1; j<=st;j++){
//                System.out.print(j+" ");
//            }
//            if(i<num){
//                st--;
//            }else{
//                st++;
//            }
//            System.out.println();
//        }
    }
}
