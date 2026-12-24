package Arrays;
import java.util.*;
public class KadaneAlgo {
    public static void kadane(int arr[]){
        int currSum = 0 ;
        int maxSum = Integer.MIN_VALUE;
        for (int i = 1; i < arr.length; i++) {
            currSum += arr[i];
            maxSum = Math.max(maxSum, currSum);
            if(currSum < 0){
                currSum = 0;
            }
        }
        System.out.println("Maximum Subarray Sum is: " + maxSum);
    }
    public static void main(String args[]){
        int arr[] = {-2, -3, 4, -1, -2, 1, 5, -3};
        kadane(arr);
    }
}