import java.util.*;
public class Basic_Function {
	
	//Length
	public static int Length(String str) {
		return str.length();
	}
	
	
	//Print all Character of a String
	public static void elements(String str) {
		System.out.println("Elements of the String are :");
		for(int i=0; i<str.length();i++) {
			System.out.println(str.charAt(i));
		}
	}
	
	//Comparison
	public static void comparison(String str1,String str2,String str3) {
		
		if(str1==str2) {
			System.out.println("Strings are equal");
		}else {
			System.out.println("Strings are not equal");
		}
		
		if(str1==str3) {
			System.out.println("Strings are equal");
		}else {
			System.out.println("Strings are not equal");
		}
		
		if(str1.equals(str3)) {
			System.out.println("Strings are equal");
		}else {
			System.out.println("Strings are not equal");
		}
		
	}
	
	//SubString
	public static String Substring(String str, int si, int ei) {
		String substr="";
		for(int i=si; i<ei; i++) {
			substr+=str.charAt(i);
		}
		return substr;
	}
	
	public static void main(String[] args) {
		String str="Hello Java";
		System.out.println("Length of String :"+Length(str));
		
		elements(str);
		
		String str1="hello";
		String str2="hello";
		String str3= new String("hello");
		comparison(str1,str2,str3);
		
		//SubString
		String strs="HelloJAVA";
		System.out.println("Sub String :"+Substring(strs,2,4));
		System.out.println(strs.substring(1,5));
		
		//CompareTo Function
		String fruits[]= {"apple", "mango", "banana"};
		
		String largest = fruits[0];
		for(int i=1; i<fruits.length; i++) {
			if(largest.compareTo(fruits[i]) < 0) {
				largest = fruits[i];
			}
		}
		 
		
	}

}
