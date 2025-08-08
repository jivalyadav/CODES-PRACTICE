package Practice;

public class NumberSwap {

	public static void main(String[] args) {
		
		int first_num=1;
		int second_num=2;
		
		System.out.println("First number before swap:"+first_num);
		System.out.println("Second number before swap:"+second_num);
		
		int temp=first_num;
		first_num=second_num;
		second_num=temp;
		
		System.out.println("First number after swap:"+first_num);
		System.out.println("Second number after swap:"+second_num);



	}

}
