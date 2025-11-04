package Recursion;

public class ReverseInteger {
    public static void main(String[] args) {
        int num=123456;
//        int rev=reverseNumber(num);
//        System.out.println("Reverse number :"+rev);
//    }
//
//    private static int reverseNumber(int num) {
//        int numberOfDigits=(int)Math.log10(num);
//        return reverseNumberHelper(num,numberOfDigits);
//
//
//    }
//
//    private static int reverseNumberHelper(int num, int numberOfDigits) {
//        if(num==0){
//            return 0;
//        }
//        int lastDigits=num%10;
//        return (lastDigits*(int)Math.pow(10,numberOfDigits))+reverseNumberHelper(num/10,numberOfDigits-1);



      int reverse=reverseNumber(num,0);
        System.out.println("Reverse Number :"+reverse);
        }

    private static int reverseNumber(int num, int rev) {
        if(num==0){
            return rev;
        }
        int rem=num%10;
        rev=rev*10+rem;
        return reverseNumber(num/10,rev
        );
    }
}


