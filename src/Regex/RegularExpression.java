package Regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegularExpression {
    public static void main(String[] args) {

        Pattern p=Pattern.compile("abb");
        Matcher matcher=p.matcher("abb");
        boolean match=matcher.matches();
        System.out.println("Result :"+match);
    }
}
