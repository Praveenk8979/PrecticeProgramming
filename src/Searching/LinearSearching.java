package Searching;

public class LinearSearching {
    public static void main(String[] args) {
        int[] arr={2,6,7,5,4,8,9,1};
        int item=8;
        for(int i=0;i< arr.length;i++){
            if(arr[i]==item){
                System.out.println("Searching element is "+i+" it's index position");
            }
        }
    }
}
