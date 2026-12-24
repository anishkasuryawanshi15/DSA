package Arrays;
import java.util.*;
public class SecondLargest {
    public static int secondLargest(int arr[]){
        Arrays.sort(arr);
        int n = arr.length;
        int largest = arr[n-1];
        for (int i=n-2; i>=0; i--) {
            if (arr[i] < largest){
                return arr[i];
            }
        }
        // Return -1 if no second largest element is found
        return -1; 
    }
    public static void main(String args[]){
        int arr[] = {2, 4, 1, 5, 3, 5};
        System.out.println("Second Largest Element is: " + secondLargest(arr));
    }
}
