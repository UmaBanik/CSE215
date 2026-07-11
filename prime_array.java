package array_leapyear;

import java.util.Scanner;

public class prime_array {
	
public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter array size: ");
		
		int size = s.nextInt();
		
		int[] arr = new int[size];
		
		System.out.println("Input array values: ");
		
		for(int i = 0 ; i<size ; i++) {
			arr[i]=s.nextInt();
		}
		
		for(int i = 0 ; i<size ; i++) {
			System.out.println("Value of index: "+i+" is: "+arr[i]);
		}
		
		int count = 0;
		
		for(int i = 0 ; i<size ; i++) {
			int flag = 0 ;
			
			for(int j=2 ; j<=arr[i]/2 ; j++) {
				if(arr[i]%j==0) {
					flag = 1; 
					break;
				}	
			}
			if(flag==0) {
				System.out.println(arr[i]+ " is a prime number");
				count++;
			}
		}
		
		System.out.println("No of prime numbers in the array = " +count);
	}

}
