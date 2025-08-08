package Practice;

public class NumberIsPrime {

	public static void main(String[] args) {
		int num=19;
		int isPrime=1;
		
		if (num==1 || num==2 || num==3)
		{
			isPrime=1;
		}
		else
		{
			int maxDivisor =num/2;
				for (int i=3;i<=maxDivisor;i++)
				{
					if (num%i==0)
					{
						isPrime=0;
						break;
					}
				}
		}
		if (isPrime==1)
		{
			System.out.println(num + " is a prime number");
		}
		else
		{
			System.out.println(num + " is not a prime number");
		}

	}

}
