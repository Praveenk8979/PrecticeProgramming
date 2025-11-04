package StringQuestions;

public class SwapString {

    public static void main(String[] args) {
        //Write a program to swap to string without using third variables;

        String name="Praveen";
        String name1="Chauhan";

        System.out.println("Before Swapping ");
        System.out.println("Name is :"+name);
        System.out.println("Name is :"+name1);

        //without third using
        name=name+name1;
        name1=name.substring(0,name.length()-name1.length());
        name=name.substring(name1.length());

        System.out.println("\n After Swapping");
        System.out.println("Name is :"+name);
        System.out.println("Name is :"+name1);
    }
}
