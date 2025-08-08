package Practice;

import java.util.Scanner;

public class NumberSwap_Output {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your first number");
		int first_num=sc.nextInt();
		
		System.out.println("Please enter your second number");
		int second_num=sc.nextInt();
		
		int temp=first_num;
		first_num=second_num;
		second_num=temp;
		
		System.out.println("First number after swap:"+first_num);
		System.out.println("Second number after swap:"+second_num);
		
		
		

	}

}
