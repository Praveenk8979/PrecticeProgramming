package Recursion;

public class ReverseString {
    public static void main(String[] args) {
        String str="Praveen";
        String rev=reverseString(str);
        System.out.println("Reverse String :"+rev);
    }

    private static String reverseString(String str) {
        if(str.isEmpty()){
            return str;
        }
        return reverseString(str.substring(1))+str.charAt(0);
    }
}
