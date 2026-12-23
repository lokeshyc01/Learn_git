//largest element in array
public class Program3 {
    public static void main(String[] args) {
        int result = largestElement(new int[]{10,2,56,29,299,292});
        System.out.println(result);
    }

    public static int largestElement(int arr[]) {

        int max = 0;

        for(int i = 1; i < arr.length ; i++){
            if(arr[i] > arr[max]) {
                max = i;
            }
        }
        return max;
    }
}
