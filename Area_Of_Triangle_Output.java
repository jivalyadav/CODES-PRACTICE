package Practice;

import java.util.Scanner;

public class Area_Of_Triangle_Output {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your value of base:");
		int base=sc.nextInt();
		
		System.out.println("Please enter your value of height:");
		int height=sc.nextInt();
		
		float Area_Of_Triangle=base*height*1/2;
		
		System.out.println("Area Of Triangle:"+Area_Of_Triangle);
		
		
		
		

	}

}
