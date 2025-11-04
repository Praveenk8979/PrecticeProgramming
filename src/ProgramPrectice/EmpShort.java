package ProgramPrectice;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;

public class EmpShort {
    public static void main(String[] args) {
        Emp[] e={
                new Emp("Praveen",23),
                new Emp("Anuj",20),
                new Emp("Deepak",20),
                new Emp("Abhi",19),
                new Emp("Suraj",19)
        };
        System.out.println("Original list :");
        printEmp(e);

        //ascending
        Arrays.sort(e, new Comparator<Emp>() {
            @Override
            public int compare(Emp e1, Emp e2) {
                if(e1.getAge()!=e2.getAge()){
                    return Integer.compare(e1.getAge(),e2.getAge());
                }
                return e1.getName().compareTo(e2.getName());
            }
        });

        System.out.println("/sorted by ascending order:");
        printEmp(e);

        //descending
        Arrays.sort(e, new Comparator<Emp>() {
            @Override
            public int compare(Emp e1, Emp e2) {
                if(e1.getAge()!=e2.getAge()){
                    return Integer.compare(e2.getAge(), e1.getAge());
                }
                return e2.getName().compareTo(e1.getName());
            }
        });

        System.out.println("\nSorted by age descending , then name:");
        printEmp(e);

    }
    private static void  printEmp(Emp[] e){
        for (Emp emp:e){
            System.out.println(emp);
        }
    }
}
