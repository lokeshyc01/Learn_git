// left rotate array by 1

import java.util.Arrays;

public class Program9 {
    public static void main(String[] args) {
    int arr[] = { 1, 9, 8, 4, 0, 0, 2, 7, 0, 6, 0, 9 };
    leftRotate(arr);
    Arrays.stream(arr).forEach(System.out::println);
    }

    public static void leftRotate(int arr[]) {
        int temp = arr[0];

        for(int i = 1; i < arr.length; i++){
            arr[i-1] = arr[i];
        }

        arr[arr.length - 1] = temp;
    }
}
