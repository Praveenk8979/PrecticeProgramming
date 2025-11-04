package StringQuestions;

public class ReverseAndSwap {
    public static void main(String[] args) {
        String[] arr={"Praveen","Deepak","Abhi","Tarun","Yatendra"};
        String item="Abhi";
        int temp=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i].equals(item)){
                System.out.println("Searching of string "+i+" index is ");
                temp=temp+1;
            }
        }
        if(temp==0){
            System.out.println("Item is not found ");
        }
    }
}
