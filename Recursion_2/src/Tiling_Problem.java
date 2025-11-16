import java.util.*;
public class Tiling_Problem {
	
	public static int tilingProblem(int n) { //2 * n(floor size)
		
		//base case
		if(n == 0 || n == 1) {
			return 1;
		}
		
		//vertical choice
		int verticalTiles = tilingProblem(n-1);
		
		//horizontal choice
		int horizontalTiles = tilingProblem(n-2);
		
		int totWays = verticalTiles + horizontalTiles;
		
		return totWays;
	}
	public static void main(String[] args) {
		System.out.println(tilingProblem(4));

	}

}
