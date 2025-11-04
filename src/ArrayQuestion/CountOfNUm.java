package ArrayQuestion;



public class CountOfNUm {
    public static void main(String[] args) {
        //Write a program to count the no of 1's in given bit array?
        //input:- {1,0,1,0,1,0,1,0}
        //output :-4
        int[] arr={1,0,1,0,1,0,1,0,1,0,1};
        int count=countOfNum(arr);

        System.out.println("Number of count of one :"+count);

    }

    private static int countOfNum(int[] arr) {
        int count=0;
        for(int a:arr){
            if(a==1){  //check the count of 0 logic  is here (if(a==0))
                count++;
            }
        }
        return count;

    }
}
