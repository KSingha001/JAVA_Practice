import java.util.*;
public class Check_for_Sorted {

	public static boolean checkfsort(int arr[], int i) {
		if(i == arr.length-1) {
			return true;
		}
		
		if(arr[i] > arr[i+1]) {
			return false;
		}
		
		return checkfsort(arr, i+1);
	}
	public static void main(String[] args) {
		int arr[]= {1,2,3,4,5};
		
		System.out.println(checkfsort(arr,0));
		
		
	}

}
