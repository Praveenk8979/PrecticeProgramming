package Regex;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegularExpression1 {

        public static void regularExpression(String re, String str){
            Pattern p=Pattern.compile(re);
            Matcher m= p.matcher(str);
            boolean match= m.matches();
            System.out.println(match);
        }

    public static void main(String[] args) {
        while (true){
            System.out.println("Enter the Regular Expression");
            Scanner sc=new Scanner(System.in);
            String re=sc.nextLine();
            System.out.println("Enter the String");
            String str=sc.nextLine();

            regularExpression(re,str);

            System.out.println("Want to exit Y/N");
            String choice=sc.nextLine();
            if(choice.equalsIgnoreCase("Y")){
                System.out.println("Thank for using regular expression");
                break;
            }
        }
    }

}
