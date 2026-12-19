package Arrays;
import java.util.*;
public class Binarysearch {
    public static int binarySearch(int arr[], int key){
        int start = 0;
        int end = arr.length - 1;
        while (start <=end){
            int mid = (start + end)/2;
            if (arr[mid] == key){
                return mid;        
            }
            if (arr[mid] < key){
                start = mid + 1;
            }
            else{
                end = mid - 1;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int arr[] = {1,2,4,6,8,10,13,15,18};
        int  key = 10;
        int result = binarySearch(arr, key);
        if (result == -1){
            System.out.println("The key is not present in the array");
        }
        else{
        System.out.println("The index of the key is: " + result);
        }
    }
}