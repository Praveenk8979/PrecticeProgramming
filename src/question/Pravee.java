package question;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Pravee {
    public static void main(String[] args) {
        List<User> list=new ArrayList<>();

        list.add(new User(1,"Praveen",23,"praveen@gmail.com"));
        list.add(new User(2, "Rohit", 22, "rohit@example.com"));
        list.add(new User(3, "Sneha", 25, "sneha@example.com"));
        list.add(new User(4, "Amit", 30, "amit@example.com"));

      //using java 8
        System.out.println("Print the ascending order..");
      //  list.sort(Comparator.comparingInt((User u)->u.age));//this is age accoring
        list.sort(Comparator.comparing(u->u.name));
        list.forEach(System.out::println);

        System.out.println();
        System.out.println("Print the descending order..");
       // list.sort(Comparator.comparingInt((User u)->u.age).reversed());//this is age accoring
        list.sort(Comparator.comparing((User u)->u.name).reversed());
        list.forEach(System.out::println);

        //without using java 8
        System.out.println();
        System.out.println("Print Ascending order..");
        Collections.sort(list, new Comparator<User>() {
            @Override
            public int compare(User o1, User o2) {
               // return o1.age-o2.age;//this is age accoring
                return o1.name.compareTo(o2.name);
            }
        });
        for(User u:list){
            System.out.println(u);
        }

        System.out.println(
        );
        System.out.println("Print Descending order..");
        Collections.sort(list, new Comparator<User>() {
            @Override
            public int compare(User o1, User o2) {
                //return o2.age-o1.age;//this is age accoring
                return o2.name.compareTo(o1.name);
            }
        });
        for (User l:list){
            System.out.println(l);
        }

        }
    }

