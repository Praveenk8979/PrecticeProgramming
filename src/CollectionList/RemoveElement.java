package CollectionList;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RemoveElement {
    //WAP  to remove duplicates from list
    public static void main(String[] args) {
        List<Integer> l=new ArrayList<>();
        l.add(4);
        l.add(3);
        l.add(5);
        l.add(4);
        l.add(7);
        l.add(7);
        l.add(3);
        l.add(5);

        System.out.println("Original list :"+l);
        removeDuplicate(l);
        System.out.println("Remove Duplicate :"+l);

    }
    public static void removeDuplicate(List<Integer> l){
       Set<Integer> set=new HashSet<>(l);
       l.clear();
       l.addAll(set);
    }
}
