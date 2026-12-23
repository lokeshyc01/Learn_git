// stock buy and sell
public class Program16 {
    public static void main(String[] args) {
        int arr[] = {4, 2, 2, 2, 4};
        System.out.println(getMaxProfit(arr));

    }

    public static int getMaxProfit(int arr[]) {
        int maxProfit = 0;                                
        for(int i = 1 ; i < arr.length ; i++) {
            if(arr[i] > arr[i-1]) {
                maxProfit += arr[i] - arr[i-1];
            }
        }
        return maxProfit;
    }
}
