package ArrayQuestion;

import java.util.HashMap;
import java.util.Map;

public class SumOfTwoArray {
    public static void main(String[] args) {
        int[] num={2,7,11,15};
        int terget=9;

        int[] result=findTwoSum(num,terget);

        if(result != null){
            System.out.println("Indices of the two numbers are :" +result[0] + "and" +result[1]);
        }else{
            System.out.println("No two sum solution found");
        }
    }

    private static int[] findTwoSum(int[] num, int terget) {

        Map<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<num.length;i++){
            int complement=terget-num[i];

            if(map.containsKey(complement)){
                return new int[] {
                        map.get(complement),i
                };
            }
            map.put(num[i],i);
        }
        return null;

    }


}
