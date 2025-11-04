package ArrayQuestion;

public class ReverseArray {

    public static void main(String[] args) {
        int[] arr={4,5,6,3,9,8};

       reverseArray(arr);
        System.out.println("Reverse Array");

        for(int a:arr){
            System.out.println(a+" ");
        }

    }

    private static void reverseArray(int[] arr) {
        int start=0;
        int end=arr.length-1;
        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            start++;
            end--;
        }
    }

}
