package array_leapyear;

import java.util.Scanner;

public class leap_year_count {
	

	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter array size: ");
		
		int size = s.nextInt();
		
		int[] arr = new int[size];
		
		System.out.println("Input years as array values: ");
		
		for(int i = 0 ; i<size ; i++) {
			arr[i]=s.nextInt();
		}
		
		for(int i = 0 ; i<size ; i++) {
			System.out.println("Value of index: "+i+" is: "+arr[i]);
		}
		
		int count = 0;
		
		for(int i = 0 ; i<size ; i++) {
			if((arr[i]%400==0) || (arr[i]%4==0 && arr[i]%100!=0))
				count++;
		}
		
		System.out.println("No of leap years in the array = " +count);
	}

}
