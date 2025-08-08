package Practice;

import java.util.Scanner;

public class ArithmeticAddition {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your first number");
		int first_num=sc.nextInt();
		
		System.out.println("Please enter your second number");
		int second_num=sc.nextInt();
		
		System.out.println("First number before addition:"+first_num);
		System.out.println("second number before addition:"+second_num);
		
		first_num+=second_num;
		
		System.out.println("First number after addition:"+first_num);
		System.out.println("First number after addition:"+second_num);



	}

}
