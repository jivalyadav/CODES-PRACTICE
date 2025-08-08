package Practice;

import java.util.Scanner;

public class Division {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your first number");
		float first_num=sc.nextFloat();
		
		System.out.println("Please enter your second number");
		float second_num=sc.nextFloat();
		
		float result=first_num/second_num;
		System.out.println("Division:"+result);

	}

}
