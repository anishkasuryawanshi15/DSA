package Arrays;
import java.util.*;
public class LinearSearch {
    public static int linearSearch(int arr[], int key){
        for (int i = 0; i<arr.length; i++){
            if(arr[i] == key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String args[]){
        int arr[] = {2,4,6,8,10,12,14,18,20};
        System.out.println("Enter the key to search: ");
        Scanner sc = new Scanner(System.in);
        int key = sc.nextInt();
        int index = linearSearch(arr, key);
        if(index == -1){
            System.out.println("Key not found in the array.");
        } else {
            System.out.println("Key found at index: " + index);
        }
    }
}