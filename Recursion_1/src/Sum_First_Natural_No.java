import java.util.*;
public class Sum_First_Natural_No {
	
	public static int sumfirst(int n) {
		if(n == 1) {
			return 1;
		}
		
		int sum= n + sumfirst(n-1);
		return sum;
	}
	public static void main(String[] args) {
		int n=5;
		System.out.println(sumfirst(n));

	}

}
