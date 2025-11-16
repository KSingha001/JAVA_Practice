import java.util.*;
public class Pair 
{
	public static void printPairs(int numbers[])
	{
		int tp=0;
		for(int i=0;i<numbers.length;i++)
		{
			int curr=numbers[i];
			for(int j=i;j<numbers.length;j++)
			{
				System.out.print("("+curr+","+numbers[j]+") ");
				tp++;
			}
			System.out.println();
		}
		System.out.println("Total number of Pairs :"+tp);
	}

	public static void main(String[] args) 
	{
		int numbers[]= {2,4,6,8,10};
		printPairs(numbers);

	}

}
