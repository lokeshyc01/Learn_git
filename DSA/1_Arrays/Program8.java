public class Program8 {

  public static void main(String[] args) {
    int arr[] = { 1, 9, 8, 4, 0, 0, 2, 7, 0, 6, 0, 9 };
    int res = moveZeroesToEnd(arr);

    for (int i = 0; i < res; i++) {
      System.out.println(arr[i]);
    }
  }

  public static int moveZeroesToEnd(int arr[]) {
    int j = 0;

    for (int i = 0; i < arr.length; i++) {
      if (arr[i] != 0) {
        int tmp = arr[i];
        arr[j] = arr[i];
        arr[i] = tmp;

        j++;
      }
    }

    return j;
  }
}
