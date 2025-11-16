import java.util.*;
public class Clear_last_ith_bit {
	
	public static int clearlastBits(int n, int i) {
		int bitMask = (~0) << i;
		return n & bitMask;
	}
	public static void main(String[] args) {
		System.out.println(clearlastBits(15, 2));
	}

}
