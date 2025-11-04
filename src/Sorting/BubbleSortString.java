package Sorting;

public class BubbleSortString {
    public static void main(String[] args) {
      String[] arr={"Rahul","Deepak","Tarun","Praveen","Yogita","Himanshi"};
      String temp;
      int flag=0;
      for(int i=0;i<arr.length;i++){
          for(int j=0;j<arr.length-1;j++){
              if(arr[j].compareTo(arr[j+1])>0){
                  temp=arr[j];
                  arr[j]=arr[j+1];
                  arr[j+1]=temp;
                  flag=1;
              }
          }
      }
      for(String a:arr){
          System.out.println("Sort String :"+a);
      }
    }
}
