package Practice;

import java.util.Scanner;

public class SwitchOperation {

	public static void main(String[] args) {
		Scanner sc=new 	Scanner (System.in);
		System.out.println("Please enter your first number");
		int first_num=sc.nextInt();
		
		System.out.println("Please enter your second number");
		int second_num=sc.nextInt();
		
		System.out.println("Press 1 for Addition, Press 2 for subtraction, Press 3 for Multiplication, Press 4 for Division, Press 5 for Modulas");
		int operation=sc.nextInt();
		
		switch (operation) {
		case 1:
			int Add=first_num+second_num;
			System.out.println("Addition="+Add);
			break;
			
		case 2:
			int Sub=first_num+second_num;
			System.out.println("Subtraction="+Sub);
			break;
			
		case 3:
			int Mul=first_num+second_num;
			System.out.println("Multiplication="+Mul);
			break;
			
		case 4:
			int Div=first_num+second_num;
			System.out.println("Division="+Div);
			break;
			
		case 5:
			int Mod=first_num+second_num;
			System.out.println("Modulas="+Mod);
			break;
			
			default:
			System.out.println("Invalid Option");
			break;
		}
		
		}
	

}
