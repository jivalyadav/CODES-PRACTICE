package Practice;

import java.util.Scanner;

public class AgeCategory_Output {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int age=sc.nextInt();
		
		if  (age>=60)
		{
			System.out.println("You are a Senior Citizen");
		}
		else if (age>=18 && age<60)
		{
			System.out.println("You are an Adult");
		}
		else if (age>=2 && age<18)
		{
			System.out.println("You are a Minor");
		}
		else
		{
			System.out.println("You are an Infant");
		}
	}

}
