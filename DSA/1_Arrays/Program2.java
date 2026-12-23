// recursive binary search
public class Program2 {
    public static void main(String[] args) {
            int arr[] = { 2, 3, 4, 10, 40 };
        int n = arr.length;
        int x = 50;
        int result = binarySearch(arr, 0, n - 1, x);
        if (result == -1)
            System.out.println(
                "Element is not present in array");
        else
            System.out.println(
                "Element is present at index " + result);
    }

    public static int binarySearch(int arr[], int low, int high, int key){

        if(high >= low) {
            int mid = (low+high)/2;

            if(arr[mid] == key) {
                return mid;
            }

            if(arr[mid] > key) {
                return binarySearch(arr, low, mid - 1, key);
            }

            if(arr[mid] < key) {
                return binarySearch(arr, mid + 1, high, key);
            }
        }
        return -1;
    }
}
