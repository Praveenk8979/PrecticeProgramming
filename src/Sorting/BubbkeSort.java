package Sorting;

public class BubbkeSort {
    public static void main(String[] args) {
        int[] arr={20,30,70,50,10,80,60};
        int temp;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1;j++){
                if(arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;

                }
            }
        }
        for(int a:arr){
            System.out.println("Bubble sorting :"+a);
        }
    }
}
