import java.util.Arrays;

public class Program6 {
    public static void main(String[] args) {
        int arr[] = new int[]{10,202,30,40};
        reveseArray(arr);
        Arrays.stream(arr).forEach(System.out::println);
    }

    public static void reveseArray(int arr[]) {
        int low = 0 , high = arr.length-1;

        while(low < high) {
            int temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;
            low++;
            high--;
        }
    }
}
