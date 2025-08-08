package Practice;

public class NestedIfElse_Example2 {

	public static void main(String[] args) {
		int first_num=99;
		int second_num=30;
		if (first_num<=second_num)
		{
			if(first_num==second_num)
			{
				System.out.println("First number is equal to second number");
			}
			else
			{
				System.out.println("First number is less  second number");
			}
		}
		else
		{
			if (first_num<100)
			{
				System.out.println("First number is less than 100");
			}
			else
			{
				System.out.println("First number is not less than 100");
			}
			System.out.println("First number is greater than second number");
		}

	}

}
