import java.util.*;
public class Assignment_1 
{
	public static boolean distinct(int num[])
	{
		for(int i=0;i<num.length;i++)
		{
			for(int j=i+1;j<num.length;j++)
			{
				if(num[i]==num[j])
				{
					return true;
				}
			}
		}
		return false;
	}

	public static void main(String[] args) 
	{
		int num[]= {5,7,6,4,5};
		System.out.println(distinct(num));
		
	}

}
