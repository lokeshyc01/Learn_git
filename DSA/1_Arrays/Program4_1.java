//second largest efficient approach
public class Program4_1 {
    public static void main(String[] args) {
                  int arr[] = {12, 35, 1, 10, 34, 1};
        // int arr[] = {10,10,10};
        System.out.println(secondLargest(arr));
    }

    public static int secondLargest(int arr[]) {
        int secondlargest = Integer.MIN_VALUE;;
        int largest = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] > largest) {
                largest = arr[i];
            } else if(arr[i] < largest && arr[i] > secondlargest) {
                secondlargest = arr[i];
            }
        }
        return secondlargest;

    }
}
