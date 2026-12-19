package Arrays;
import java.util.*;
public class LargestValue {
    public static int largestValue(int arr[]){
        int largest = Integer.MIN_VALUE;
        for (int i=0; i<arr.length; i++){
            if(arr[i] > largest){
                largest = arr[i];
            }
        }
        return largest;
    }
    public static void main(String args[]){
        int arr[] = {1,2,4,6,3,5};
        System.out.println("The largest value in the array is: " + largestValue(arr));
    }    
}