package ArrayQuestion;

public class FindTheThirdElement {
    public static void main(String[] args) {
        int[] arr = {3, 2, 9, 8, 7, 6, 4};
        int temp;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[i] < arr[j]) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }

            System.out.println("Find the elements :" + arr[2]);
        }
    }
