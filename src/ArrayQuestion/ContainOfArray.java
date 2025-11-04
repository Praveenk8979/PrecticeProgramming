package ArrayQuestion;

public class ContainOfArray {
    //Check if an array contains a certain value.
    public static void main(String[] args) {
        int[] num={3,5,7,10,7,9,2};

        int target=5;
        boolean value=containsArray(num,target);

        if (value){
            System.out.println("This is contain any "+target);
        }else{
            System.out.println("This is not contain any "+target);
        }
    }
    public static boolean containsArray(int[] arr,int target){
        for(int num:arr){
            if (num==target){
                return true;
            }
        }
        return false;
    }


}
