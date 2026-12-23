public class Program7 {

  public static void main(String[] args) {
    int arr[] = new int[] { 10, 202, 30, 30, 30, 40, 40 };
    int ress = removeDuplicates(arr);
    for (int i = 0; i < ress; i++) {
      System.out.println(arr[i]);
    }
  }

  // Naive approach time 0(n) space 0(n)
  //   public static int removeDuplicates(int arr[]) {
  //     int temp[] = new int[arr.length];

  //     temp[0] = arr[0];
  //     int j = 1;
  //     for (int i = 1; i < arr.length; i++) {
  //       if (arr[i] != temp[j - 1]) {
  //         temp[j] = arr[i];
  //         j++;
  //       }
  //     }

  //     for (int i = 0; i < temp.length; i++) {
  //       arr[i] = temp[i];
  //     }

  //     return j;
  //   }

  public static int removeDuplicates(int arr[]) {
    int res = 1;
    for (int i = 1; i < arr.length; i++) {
      if (arr[i] != arr[res - 1]) {
        arr[res] = arr[i];
        res++;
      }
    }
    return res;
  }
}
