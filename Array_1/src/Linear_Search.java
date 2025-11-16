import java.util.*;
public class Linear_Search 
{
//	public static int linear(int numbers[],int key)
//	{
//		for(int i=0;i<numbers.length;i++)
//		{
//			if(numbers[i]==key)
//			{
//				return i;
//			}
//		}
//		return -1;
//	}

	public static int linear(String menu[],String key_str)
	{
		for(int i=0;i<menu.length;i++)
		{
			if(menu[i].equalsIgnoreCase(key_str))
			{
				return i;
			}
		}
		return -1;
	}
	
	public static void main(String[] args) 
	{
//		int numbers[]= {2, 4, 6, 8, 10, 12, 14, 16};
//		int key=10;
		
		String menu[]= {"dosa","chole","samosa","idli"};
		String key_str="chole";
		
//		int index=linear(numbers, key);
		
		int index_str = linear(menu, key_str);
		
		if(index_str == -1)
		{
			System.out.println("NOT Found");
		}
		else
		{
			System.out.println("Key is at index :"+index_str);
		}
	}
}
