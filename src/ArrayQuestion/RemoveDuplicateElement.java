package ArrayQuestion;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicateElement {
    public static void main(String[] args) {
//        int[] a={1,2,3,4,5,6,3,4,2,5,7,8,2};
//        int[] num=removeDuplicate(a);
//
//        System.out.println("Remove duplicate element of array :"+ Arrays.toString(num));
//    }
//
//    private static int[] removeDuplicate(int[] a) {
//        Arrays.sort(a);
//        int n=a.length;
//
//        if(n==0 || n==1){
//            return  a;
//
//        }
//
//        int[] temp=new int[n];
//        int j=0;
//
//        for(int i=0;i<n-1;i++){
//            if(a[i]!=a[i+1]){
//                temp[j++]=a[i];
//            }
//        }
//
//        temp[j++]=a[n-1];
//
//        int[] result=new int[j];
//        for(int i=0;i<j;i++){
//            result[i]=temp[i];
//        }
//
//        return result;

        int[] arr={1,2,3,4,5,4,3,2,4,6,7,8,9,7,6,5,4,3,6,8};
        int[] num=removeDuplicate(arr);
        System.out.println("Remove Duplicates :"+Arrays.toString(num));
    }
    private static int[] removeDuplicate(int[] arr){
        Set<Integer> set=new HashSet<>();
        for(int i:arr){
            set.add(i);
        }
        int[] result=new int[set.size()];
        int index=0;
        for(int value:set){
            result[index++]=index;

        }
        return result;
    }
}
