//Second largest

public class Program4 {

    public static void main(String[] args) {
        //   int arr[] = {12, 35, 1, 10, 34, 1};
        int arr[] = {10,10,10};
        System.out.println(secondLargest(arr));
    }

    public static int largest(int arr[]){
        int largest = 0;

        for(int i = 0; i < arr.length ; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }
        return largest;
    }

    public static int secondLargest(int arr[]) {
        int largest = largest(arr);
        int secondLargest = -1;

        for(int i = 0; i < arr.length; i++){

            if(arr[i] != largest) {
                if(arr[i] > secondLargest) {
                    secondLargest = arr[i];
                }
            }

        }
        return secondLargest;
    }
}