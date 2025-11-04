package Recursion;

public class IntegerPalindrome {

    public static void main(String[] args) {

        int num=12321;
        boolean palin=isPalindrome(num);

        System.out.println("Palindrome number is "+num+" : "+palin);
    }

    private static boolean isPalindrome(int num) {
        if(num<0){
            return false;
    }

        String numstr=Integer.toString(num);
        return isPalindromeHelper(numstr,0,numstr.length()-1);

//    private static boolean isPalindrome(int num) {
//
//        if(num<0){
//            return false;
//        }
//
//        int numberOfDigit=(int)Math.log10(num)+1;
//        return ispalindromeHelper(num,numberOfDigit);
//    }
//
//    private static boolean ispalindromeHelper(int num, int numberOfDigit) {
//        if(numberOfDigit <= 1){
//            return  true;
//        }
//
//        int div=(int)Math.pow(10,numberOfDigit-1);
//
//        int firstDigit=num/div;
//        int lastDigits=num%10;
//
//        if(firstDigit != lastDigits){
//            return false;
//        }
//
//        int rem=(num%div)/10;
//        return ispalindromeHelper(rem,numberOfDigit-2);




    }

    private static boolean isPalindromeHelper(String numstr, int start, int end) {

        if(start>=end){
            return true;
        }
        if(numstr.charAt(start) != numstr.charAt(end)){
            return false;
        }
        return isPalindromeHelper(numstr,start+1,end-1);

    }
}
