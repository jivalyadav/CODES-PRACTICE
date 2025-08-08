package Practice;

public class And_Or_Not_Operator {

	public static void main(String[] args) {
		int first_num=1;
		int second_num=2;
		
		//&& - AND operator
		
		System.out.println("AND condition:"+(first_num>0 & second_num>0));
		
		// || - OR operator
		
		System.out.println("OR condition:"+(first_num>0 || second_num>0));
		
		// ! - NOT operator
		
		System.out.println("NOT condition:" + !(first_num>0));



	}

}
