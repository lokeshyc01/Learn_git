// rotate by n places

import java.util.Arrays;

public class Program10 {

  public static void main(String[] args) {
    int arr[] = { 1, 9, 8, 4, 0, 0, 2, 7, 0, 6, 0, 9 };
    rotateByNPlaces(arr,3);
    Arrays.stream(arr).forEach(System.out::println);
  }


  public static void rotateByNPlaces(int arr[], int n) {
    for (int i = 0; i < n; i++) {
      leftRotate(arr);
    }
  }

  public static void leftRotate(int arr[]) {
    int temp = arr[0];

    for (int i = 1; i < arr.length; i++) {
      arr[i - 1] = arr[i];
    }

    arr[arr.length - 1] = temp;
  }


}
