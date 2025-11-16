import java.util.*;
public class Assignment_1 
{
	public static int Count(int arr[][])
	{
		//brute force O(n^2)
		int count=0;
 		for(int i=0; i<arr.length; i++)
		{
			for(int j=0; j<arr[0].length;j++)
			{
				if(arr[i][j]==8)
				{
					count++;
				}
			}
		}
 		return count;			
		
	}

	public static void main(String[] args) 
	{
		int arr[][]= {{4,7,8},
						{8,8,7}};
		System.out.println(Count(arr));	
	}

}
