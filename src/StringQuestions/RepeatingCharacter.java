package StringQuestions;

import java.util.HashSet;

public class RepeatingCharacter {
    public static void main(String[] args) {
        String str="abcabcbb";
        int length=repeating(str);
        System.out.println("Repeating Character :"+length);
    }
    public static  int repeating(String str){
        int left=0,right=0,maxlength=0;
        HashSet<Character> set=new HashSet<>();
        while(right< str.length()){
            if(!set.contains(str.charAt(right))){
                set.add(str.charAt(right));
                maxlength=Math.max(maxlength,right-left+1);
                right++;
            }else{
                set.remove(str.charAt(left));
                left++;
            }
        }
        return maxlength;
    }

}
