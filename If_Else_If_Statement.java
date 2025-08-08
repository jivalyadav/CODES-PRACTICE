package Practice;

public class If_Else_If_Statement {

	public static void main(String[] args) {
		int grade=55;
		
		if (grade>90)
		{
			System.out.println("A+");
		}
		else if (grade>=80 && grade<90)
		{
			System.out.println("A");
		}
		else if (grade>=70 && grade<80)
		{
			System.out.println("B");
		}
		else if (grade>=60 && grade<70)
		{
			System.out.println("B-");
		}
		else if (grade>=50 && grade<60)
		{
			System.out.println("C");
		}
		else 
		{
			System.out.println("D");

		}
		
	}

}
