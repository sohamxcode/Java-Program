package soham;

import java.util.Scanner;

public class Task1 {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		
		int num =sc.nextInt();
		if(num%2==0) {
			System.out.println("The entered no is even");
		}
		else {
			System.out.println("The entered number is odd");
		}
	}

}
