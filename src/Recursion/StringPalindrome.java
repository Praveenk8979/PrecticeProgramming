package Recursion;

public class StringPalindrome {
    public static void main(String[] args) {
        String str="racecar";

        boolean isPalin=stringPalindrome(str);
        System.out.println("Is the string \""+str+"\" a palindrome "+   isPalin);

    }

    private static boolean stringPalindrome(String str) {

        if(str.length()<=1){
            return true;
        }
        if(str.charAt(0)!=str.charAt(str.length()-1)){
            return false;
        }
        return stringPalindrome(str.substring(1,str.length()-1));
    }
}
