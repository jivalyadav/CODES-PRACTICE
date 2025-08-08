package Practice;

import java.util.Scanner;

public class UserInputDemo {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		//scanner is a class which is allowed to get input from console window
		//sc is a object of class scanner
		//new is a keyword which is used to create object
		
		System.out.println("Please eneter name:");
		String name=sc.nextLine();
		System.out.println(name);
		System.out.println("Your name is" +name);
		
		System.out.println("PLease enter age:");
		String age=sc.nextLine();
		System.out.println(age);
		System.out.println("Your age is" +age);
		
		System.out.println("Please enter your percentage:");
		String percentage=sc.nextLine();
		System.out.println(percentage);
		System.out.println("Your percentage is" +percentage);
	
	}

}
