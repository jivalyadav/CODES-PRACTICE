package Practice;

import java.util.Scanner;

public class Practice1 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your first number:");
		float num_1 =sc.nextFloat();
		
		System.out.println("Enter your first number:");
		float num_2 =sc.nextFloat();
		
		float AddResult = num_1 + num_2;
		System.out.println("Addition: "+AddResult);
		
		float SubResult = num_1 - num_2;
		System.out.println("Subtraction: "+SubResult);
		
		float MulResult = num_1 * num_2;
		System.out.println("Multiplication: "+MulResult);
		
		float DivResult = num_1 / num_2 ;
		System.out.println("Division: "+DivResult);
				
	}

}
