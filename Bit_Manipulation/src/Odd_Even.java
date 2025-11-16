import java.util.*;
public class Odd_Even {
	
	public static void oddeven(int n) {
		
		int bitMask = 1;
		if((n & bitMask) == 0) {
			//even
			System.out.println("Even Number");			
		}else {
			//odd
			System.out.println("Odd Number");
		}
	}

	public static void main(String[] args) {
		oddeven(3);
		oddeven(11);
		oddeven(14);

	}

}
