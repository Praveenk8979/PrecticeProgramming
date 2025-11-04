package ArrayQuestion;

public class Matrix {
    public static void main(String[] args) {
        int[][] arr=new int[3][3];
        int value=1;

        //using two for loop
//        for(int i=0; i<3;i++){
////            for(int j=0;j<3;j++){
////                arr[i][j]=value;
////                value++;
////            }
////        }
        //using one for loop
        System.out.println("Matrix Print");
        for(int i=0;i<9;i++){
            int row=i/3;
            int col=i%3;
            arr[row][col]=value;
            value++;
        }
        for(int i=0;i<3;i++){
            for(int j=0; j<3; j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
