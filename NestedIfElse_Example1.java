package Practice;

public class NestedIfElse_Example1 {

	public static void main(String[] args) {
		int amount=5000;
		int balance=10000;
		if (amount>=100)
		{
			if (amount<=balance)
			{
				System.out.println("Amount Withdrawal");
			}
			else
			{
				System.out.println("Amount should not be less than 100");
			}
		}
		else
		{
			System.out.println("Amount should not be less than 100");
		}

	}

}
