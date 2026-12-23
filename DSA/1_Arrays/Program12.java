// Leader in array
public class Program12 {

  public static void main(String[] args) {
    int arr[] = { 1, 9, 8, 4, 0, 0, 2, 7, 0, 6, 0, 9 };
    // findLeader(arr);
    findLeaderv2(arr);
  }
//Brute force
  public static void findLeader(int arr[]) {
    for (int i = 0; i < arr.length; i++) {
      boolean isLeader = true;
      for (int j = i + 1; j < arr.length; j++) {
        if (arr[i] < arr[j]) {
          isLeader = false;
          break;
        }
      }

      if (isLeader) {
        System.out.println("leaders " + arr[i] + " ");
      }
    }
  }
// optimal approach
  public static void findLeaderv2(int arr[]) {
    int rightMax = 0;
    for(int i = arr.length - 1 ; i >= 0; i--) {
        if(arr[i] > rightMax) {
            System.out.println("Leaders " +arr[i]);
            rightMax = arr[i];
        }
    }
  }
}
