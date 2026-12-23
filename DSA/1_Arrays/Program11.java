//reverse array by N places optimal approach
import java.util.Arrays;

public class Program11 {

  public static void main(String[] args) {
    int arr[] = { 1, 9, 8, 4, 0, 0, 2, 7, 0, 6, 0, 9 };
    rotateByNPlaces(arr, arr.length, 3);
    Arrays.stream(arr).forEach(System.out::println);
  }

  public static void rotateByNPlaces(int arr[], int n, int d) {
    reverse(arr, 0, d - 1);
    reverse(arr, d, n - 1);
    reverse(arr, 0, n - 1);
  }

  public static void reverse(int arr[], int low, int high) {
    while (low < high) {
      int temp = arr[low];
      arr[low] = arr[high];
      arr[high] = temp;

      low++;
      high--;
    }
  }
}
