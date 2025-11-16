import java.util.*;
public class Print_X_Power {
	
	public static int printxpower(int x, int n) {
		if(n == 0) {
			return 1;
		}
		return x * printxpower(x, n-1);
	}
	
	public static void main(String[] args) {
		System.out.println(printxpower(2, 10));

	}

}
