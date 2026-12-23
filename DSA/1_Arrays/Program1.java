//Binary Search
public class Program1 {
    public static void main(String[] args) {
                int arr[] = { 2, 3, 4, 10, 40 };
        int x = 10;
        int result = binarySearch(arr, x);
        System.out.println(result);
    }

    private static int binarySearch(int []arr , int key) {
        int low = 0, high = arr.length - 1;

        while(low < high) {
            int mid = (low + high) / 2;

            if(arr[mid] == key){
                return mid;
            }

            if(arr[mid] > key){
                high = mid - 1;
            } 

            if(arr[mid] < key){
                low = mid + 1;
            }
        }
        return -1;
    }
}