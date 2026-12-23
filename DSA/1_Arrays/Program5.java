public class Program5 {
    public static void main(String args[]) {
        
        // System.out.println(checkIfSorted(new int[]{10,2,29,3}));
        System.out.println(checkIfSorted(new int[]{10}));

    }

    public static boolean checkIfSorted(int arr[]) {
        for(int i = 1; i < arr.length; i++) {
            if(arr[i] < arr[i-1]) {
                return false;
            }
        }
        return true;
    }
}
