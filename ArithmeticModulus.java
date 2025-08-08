package Practice;

import java.util.Scanner;

public class ArithmeticModulus {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your first number");
		float first_num=sc.nextFloat();
		
		System.out.println("Please enter your second number");
		float second_num=sc.nextFloat();
		
		System.out.println("First number before Modulus:"+first_num);
		System.out.println("second number before Modulus:"+second_num);
		
		first_num%=second_num;
		
		System.out.println("First number after Modulus:"+first_num);
		System.out.println("First number after Modulus:"+second_num);


	}

}
