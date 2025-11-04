package Searching;

public class SearchingForString
{
    public static void main(String[] args) {
        String[] arr={"Praveen","Deepak","Tarun","Anuj","Jyoti","Gautam"};
        String item="Anuj";
        int temp=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i].equals(item)){
                System.out.println("Searching is element is  "+i+" it's index position");
                temp=temp+1;
            }
        }
        if(temp==0){
            System.out.println("Item is not found");
        }
    }
}
