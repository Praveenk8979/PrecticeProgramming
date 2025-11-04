package ProgramPrectice;

import java.util.HashMap;
import java.util.Map;

public class FrequencyCount {

    public static void main(String[] args) {
        //Input String
        String name="Praveen Chauhan";

        Map<Character,Integer> freq=new HashMap<>();

        for(char c:name.toCharArray()){
            freq.put(c,freq.getOrDefault(c,0)+1);
        }

        System.out.println("Total characters in string :"+name.length());

        System.out.println("Character frequencies :");
        for(Map.Entry<Character,Integer> entry: freq.entrySet()){
            System.out.println("Character '"+entry.getKey()+"': "+entry.getValue()+"times");
        }
    }
}
