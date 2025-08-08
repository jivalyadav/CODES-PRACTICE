package Practice;

import java.util.Scanner;

public class AreaOfSqaure_OUTPUT {

	public static void main(String[] args) {

		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your side:");
		int side=sc.nextInt();
		
		int area_of_square=side*side;
		System.out.println("Area of square:"+area_of_square);
	}

}
