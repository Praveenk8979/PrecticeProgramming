package ArrayQuestion;

public class MaxAndMin {
    public static void main(String[] args) {
        int[] arr={3,5,6,4,8,9,2};
        int min=arr[0];
        //minimum number

        for(int i=0;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }

        System.out.println("Minimum number is "+min);
        //maximum number
//        for(int i=1;i<arr.length;i++){
//            if(arr[i]>max){
//                max=arr[i];
//            }
//        }
//        System.out.println("Max is "+max);
    }
}
