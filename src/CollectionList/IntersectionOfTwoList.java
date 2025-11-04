package CollectionList;

import java.util.*;

public class IntersectionOfTwoList {
    //WAP to find the intersection of two lists
    public static void main(String[] args) {
        List<Integer> l = Arrays.asList(1, 2, 3, 4, 5,6);
        List<Integer> ll = Arrays.asList(4, 5, 6, 7, 8);

        List<Integer> inter = findINtersection(l, ll);
        System.out.println("Intersection of list1 and list2 :"+inter);

    }
    public static List<Integer> findINtersection(List<Integer> l,List<Integer> ll){
        Set<Integer> set=new HashSet<>(l);
        List<Integer> intersection=new ArrayList<>();
        for(int num:ll){
            if(set.contains(num)){
                intersection.add(num);
            }
        }
        return intersection;
    }
}

