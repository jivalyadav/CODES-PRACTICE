package Practice;

import java.util.Scanner;

public class AreaOfCricle_Output {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your Radius:");
		int Radius=sc.nextInt();
		
		float Pi=22/7;
		
		float Area_of_Circle=(Pi)*Radius*Radius;
		
		System.out.println("Area Of Cricle:"+Area_of_Circle);

	}

}
