package easy;

import java.util.Scanner;

public class VowelorConsonant {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Character : ");
		
		char c = sc.next().charAt(0);
		
		if(c =='A'||c =='I'|| c =='O'|| c =='U'||c =='E'||c =='a'||c =='e'||c =='e'||c =='i'||c =='o'||c =='u') {
			System.out.println(c+" is Vowel");
		}else {
			System.out.println(c+" is Consonant ");
		}
	}

}
