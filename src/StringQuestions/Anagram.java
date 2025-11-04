package StringQuestions;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Locale;

public class Anagram {
    public static void main(String[] args) {
        String str1="praveen";
        String str2="veenpra";

        boolean result=isAnagram(str1,str2);
        System.out.println("Are the two String anagrams:"+result);
    }
    public static boolean isAnagram(String str1,String str2){
        str1=str1.replaceAll("\\s","");
        str2=str2.replaceAll("\\s","");

        if(str1.length()!=str2.length()){
            return false;
        }

        char[] arr1=str1.toCharArray();
        char[] arr2=str2.toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);
        return Arrays.equals(arr1,arr2);
    }

}
