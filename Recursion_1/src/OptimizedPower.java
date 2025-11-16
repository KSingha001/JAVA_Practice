import java.util.*;
public class OptimizedPower {
	
	public static int optimizedpower(int a, int n) {
		if(n == 0) {
			return 1;
		}
		//O(n)
		//int halfPowerSq = optimizedpower(a, n/2) * optimizedpower(a, n/2);
			
		int halfPower = optimizedpower(a, n/2);
		int halfPowerSq = halfPower * halfPower;
		
		//n is odd
		if(n % 2 != 0) {
			halfPowerSq = a * halfPowerSq;
		}
		
		return halfPowerSq;
	}
	
	public static void main(String[] args) {
		int a=2;
		int n=10;
		System.out.println(optimizedpower(a, n));
	}

}
