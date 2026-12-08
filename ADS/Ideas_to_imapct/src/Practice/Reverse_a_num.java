package Practice;

import java.util.Scanner;

public class Reverse_a_num {
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
		
		int num = sc.nextInt();
		System.out.println("Enter a Number");
		
		String str = String.valueOf(num);
		
		StringBuilder sb = new StringBuilder(str);
		
		sb.reverse();		
		
		System.out.println("Reversed Number is :" + sb);
	}
}
