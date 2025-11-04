package CollectionList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ListPalindrome {
    //WAp to check it a given list is a palindrome (reads the same forwards and backwords)
    public static void main(String[] args) {
        List<Integer> l= Arrays.asList(1,2,3,4,5,4,3,2,1);
        List<Integer> ll=Arrays.asList(1,2,3,4,5,6,7,8,9);

        System.out.println("Is list 1 a palindrome :"+isPalindrome(l));
        System.out.println("Is list 2 a palindrome :"+isPalindrome(ll));

    }
    public static boolean isPalindrome(List<Integer> l){
        int left=0;
        int right=l.size()-1;
        while (left<right){
            if(!l.get(left).equals(l.get(right))){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
