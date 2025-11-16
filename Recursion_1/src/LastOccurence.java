import java.util.*;
public class LastOccurence {
	
	public static int lastoccurence(int arr[], int key, int i) {
		if(i == arr.length) {
			return -1;
		}
		int isFound = lastoccurence(arr, key, i+1);
		
		if(isFound == -1 && arr[i] == key) {
			return i;
		}
		
		return isFound;
	}
	
	public static void main(String[] args) {
		int arr[] = {5, 6, 5, 3, 4, 7, 6, 1, 6, 4};
		System.out.println(lastoccurence(arr,5,0));

	}

}
