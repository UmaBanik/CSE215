package switchcase_vowel;

import java.util.Scanner;

public class vowel_consonant {
	
	public static void main(String[] args) {
		
		Scanner s = new Scanner(System.in);
		
		System.out.println("Enter a letter/character: ");    
        char charac = s.next().charAt(0);
		
		switch(charac) {
		
		case 'a': case 'e': case 'i': case 'o': case 'u': 
		case 'A': case 'E': case 'I': case 'O': case 'U':
			System.out.println("It is a vowel");
			break;
			
		default: 
			System.out.println("It is a consonant");
		}

	}

}
