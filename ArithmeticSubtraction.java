package Practice;

import java.util.Scanner;

public class ArithmeticSubtraction {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your first number");
		int first_num=sc.nextInt();
		
		System.out.println("Please enter your second number");
		int second_num=sc.nextInt();
		
		System.out.println("First number before subtraction:"+first_num);
		System.out.println("second number before subtraction:"+second_num);
		
		first_num-=second_num;
		
		System.out.println("First number after subtraction:"+first_num);
		System.out.println("First number after subtraction:"+second_num);


	}

}
