package StringQuestions;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class NonRepeating {
    //using LinkedHashMap
    public static void main(String[] args) {
//     String str="swiss";
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string value:");
        String str=sc.nextLine();
     Character result=nonRepeating(str);
        System.out.println("First non-Repeating Character:"+result);
    }
    public static Character nonRepeating(String str){
        //using LinkedHashMap
//        Map<Character,Integer> map=new LinkedHashMap<>();
//
//        for(char ch:str.toCharArray()){
//            map.put(ch,map.getOrDefault(ch,0)+1);
//        }
//
//        for(Map.Entry<Character,Integer> entry: map.entrySet()){
//            if(entry.getValue()==1){
//                return entry.getKey();
//            }
//        }
//        return null;

       int[] freq=new int[256];

       for(int i=0;i<str.length();i++){
           freq[str.charAt(i)]++;
       }

       for(int i=0;i<str.length();i++){
           if(freq[str.charAt(i)]==1){
               return str.charAt(i);
           }
       }
       return '_';
    }
}
