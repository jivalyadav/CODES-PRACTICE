package Practice;

public class IncrementDecrement {
	
	public static void main(String[] args) { 
		int first_num=1;
		int second_num=1;
		
		System.out.println("Value of first_num:"+first_num);
		System.out.println("Value of first_num:" +(first_num+1));
		
		//Increment Operator - Used to increment the value of variable with 1
		//post increment and pre increment
	
		//post increment- variable_name++c; variable_name+1;

		System.out.println("Value of first_num to apply before increment:"+(first_num++));
		System.out.println("Value of first_num after increment:"+(first_num));

		//pre increment- variable_name--; variable_name-1
		
		System.out.println("Value of second_num to apply after increment:"+(++second_num));
		System.out.println("Value of second_num to apply after increment:"+(second_num));
		
		int third_num=2;
		int fourth_num=2;
		
		//Decrement Operator - Used to Decrement the value of variable with 1
	    //post Decrement and pre Decrement
		
		//post Decrement- variable_name--c; variable_name-1;
		
		System.out.println("Value of third_num to apply before Decrement:"+(third_num--));
		System.out.println("Value of third_num after Decrement:"+(third_num));
		
		//pre Decrement- variable_name--; variable_name-1
		
		System.out.println("Value of fourth_num to apply before Decrement:"+(--fourth_num));
		System.out.println("Value of fourth_num after Decrement:"+(fourth_num));






		
	}

}
