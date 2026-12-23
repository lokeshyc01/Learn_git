//find max difference between arr[j] - arr[i] such that j > i
public class Program14 {

    public static void main(String[] args) {
        
    }

    // brute force approach
    public static int findMaxDiff(int arr[]) {

        int maxDiff = arr[1] - arr[0];
        for(int i = 0 ; i < arr.length ; i++){
            for(int j = i+1 ; j < arr.length ; i++) {
                if(arr[j] - arr[i] > maxDiff) {
                    maxDiff = arr[j] - arr[i];
                }
            }
        }
        return maxDiff;
    }  
    
    // Optimal approach
    public static int findMaxDiffV2(int arr[]) {
        int maxDiff = arr[1] - arr[0];
        int minElement = arr[0];
        for(int i = 1; i < arr.length ; i++) {
            if(arr[i] - minElement > maxDiff) {
                maxDiff = arr[i] - minElement;
            }

            if(minElement > arr[i]) {
                minElement = arr[i];
            }
        }
        return maxDiff;
    }
}
