package easy;

public class LargestofThreeNumbers {

	public static void main(String[] args) {
		int a = 12;
		int b = 74;
		int c = 45;
		
		if(a > b && a > c) {
			System.out.println(a+" is largest number");
		}else if(b> a && b > c) {
			System.out.println(b+" is largest number");
		}else {
			System.out.println(c+" is largest number");
		}
		

	}

}
