// frequencies in sorted array
public class Program15 {
    public static void main(String[] args) {
        int arr[] = {1, 1, 1, 2, 3, 3, 5, 5, 8, 8, 8, 9, 9, 10};
        countFrequencies(arr);
    }

 public static void countFrequencies(int arr[]) {
    int i = 1, frequency = 1;

    while(i < arr.length) {

        while(i < arr.length && arr[i] == arr[i-1]) {
            frequency++;
            i++;
        }

        System.out.println("Element "+ arr[i-1] + " frequency "+ frequency);
        frequency = 1;
        i++;
    }

    if(arr.length == 1 || arr[arr.length - 1] != arr[arr.length - 2]) {
        System.out.println("Element "+ arr[arr.length-1] + " frequency "+ frequency);
    }
 }
}
