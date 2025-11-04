package CollectionList;


import javax.xml.transform.Source;
import java.util.ArrayList;
import java.util.List;

public class ReverseList {
    //WAP to reverse the elements of a list
    public static void main(String[] args) {
        List<Integer> l=new ArrayList<>();
        l.add(94);
        l.add(45);
        l.add(67);
        System.out.println("Orginal list "+l);

        reverse(l);
        System.out.println("Reverse list "+l);
    }

    public static void reverse(List<Integer> l){
       int left=0;
       int right=l.size()-1;
       while(left<right){
           int temp=l.get(left);
           l.set(left,l.get(right));
           l.set(right,temp);

           left++;

           right--;
        }
    }
}
