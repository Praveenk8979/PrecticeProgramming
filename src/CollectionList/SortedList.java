package CollectionList;

import java.util.ArrayList;
import java.util.List;


public class SortedList {
    //WAP that take 2 list of integer and manage then in a single sorted list without using a build in function

    public static void main(String[] args) {
        List<Integer> l=new ArrayList<>();
        l.add(1);
        l.add(5);
        l.add(7);

        List<Integer> ll=new ArrayList<>();
        ll.add(2);
        ll.add(4);
        ll.add(6);

        List<Integer> sort = mergeSorted(l,ll);
        System.out.println("Merged and sort list :"+sort);
    }
    public static List<Integer> mergeSorted(List<Integer> l, List<Integer> ll){
        List<Integer> merge=new ArrayList<>();
        int i=0,j=0;
        while(i<l.size() && j<ll.size()){
            if(l.get(i) < ll.get(j)){
                merge.add(l.get(i));
                i++;
            }else{
                merge.add(ll.get(j));
                j++;
            }
        }
        while(i<l.size()){
            merge.add(l.get(i));
            i++;
        }
        while(j<ll.size()){
            merge.add(ll.get(j));
            j++;
        }

        return merge;

    }

}
