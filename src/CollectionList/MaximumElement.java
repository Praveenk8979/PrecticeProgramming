package CollectionList;

import java.util.ArrayList;
import java.util.List;

public class MaximumElement {
    public static void main(String[] args) {
        List<Integer> l=new ArrayList<>();
        l.add(34);
        l.add(45);
        l.add(67);
        l.add(87);
        l.add(95);

        int max=findMax(l);
        System.out.println("Maximum element is "+max);
    }
    public static int findMax(List<Integer> l){

        if(l==null ||l.isEmpty()){
            throw  new IllegalArgumentException("List is empty");
        }
        int max=l.get(0);

        for(int i=1;i<l.size();i++){
            if(l.get(i)>max){
                max=l.get(i);
            }
        }
        return max;
    }
}
