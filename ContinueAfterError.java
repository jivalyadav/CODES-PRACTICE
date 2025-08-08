package Practice;

import java.util.Scanner;

public class ContinueAfterError {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String isContinue="y";
				
		while (isContinue.equals("y"));
		
		System.out.println("Please enter number");
		int number=sc.nextInt();
		
		if(number%2==0)
		{
			System.out.println(number + "is even");
		}
		else
		{
			System.out.println(number + "is odd");
		}
		System.out.println("Do you want to continue? Press Y for Yes or Press N for No");
		isContinue=sc.next();
	}

}
