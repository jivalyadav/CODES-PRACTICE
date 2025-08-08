package Practice;

import java.util.Scanner;

public class Divisible_By_3_Output {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your number");
		int number=sc.nextInt();
		
		if (number%3==0)
		{
			System.out.println("Number is divisible by 3");
		}
		else
		{
			System.out.println("Number is not divisible by 3");
		}
	}

}
