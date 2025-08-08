package Practice;

import java.util.Scanner;

public class TableOfGivenNum {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Please enter your number");
		int num=sc.nextInt();
		
		for (int i=1;i<=10;i++)
		{
			int result=num*i;
			System.out.println(num +" x " +i+ " = " +result);
		}

	}

}
