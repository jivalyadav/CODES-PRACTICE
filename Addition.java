package Practice;

import java.util.Scanner;

public class Addition {

	public static void main(String[] args) {
		//Arithmetic operation are used to perform arithmetic calculations 
		//Addition, Subtraction, Multiplication, Division, Modulus
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your first number");
		int first_num=sc.nextInt();
		
		System.out.println("Please enter your second number");
		int second_num=sc.nextInt();
		
		int result=first_num+second_num;
		System.out.println("Addition:"+result);
		

	}

}
