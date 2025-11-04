package Regex;


import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegularExpressionDynamic {

    //Create RE that accept alphanumeric characters only
    //Create RE that accept 10 digits number only
    //Write a EX to match email address
    //write a RE for matching username that contain numbers , letters and @ $ only

    public static void regularExpressionRE(String re,String str){
        Pattern p=Pattern.compile(re);
        Matcher m=p.matcher(str);
        boolean match=m.matches();
        System.out.println(match);
    }
    public static void main(String[] args) {

       while (true){
           System.out.println("Enter regular expression");
           Scanner sc=new Scanner(System.in);
           String re=sc.nextLine();
           System.out.println("Enter the String");
           String str=sc.nextLine();
           regularExpressionRE(re,str);

           System.out.println("Want to exit [Y/N]");
           String choice=sc.nextLine();
           if(choice.equalsIgnoreCase("Y")){
               System.out.println("Thank U for using this code");
               break;
           }

       }
    }
}
