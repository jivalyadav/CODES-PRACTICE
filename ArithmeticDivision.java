package Practice;

import java.util.Scanner;

public class ArithmeticDivision {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your first number");
		float first_num=sc.nextFloat();
		
		System.out.println("Please enter your second number");
		float second_num=sc.nextFloat();
		
		System.out.println("First number before Division:"+first_num);
		System.out.println("second number before Division:"+second_num);
		
		first_num/=second_num;
		
		System.out.println("First number after Division:"+first_num);
		System.out.println("First number after Division:"+second_num);


	}

}
