import java.util.*;
	class Q23{
		public static void main(String args[]){
			
			System.out.println("Enter the 1st Value = ");
			Scanner input = new Scanner(System.in);
			int x = input.nextInt();
			
			System.out.println("Enter the 2nd Value = ");
			int y = input.nextInt();
			
			if (x < y) {
				System.out.println("The first number is less than the second number");
			} else if (x > y){
			System.out.println("The first number is greater than the second number");
			} else if (x == y){
			System.out.println("Both are equal");
			}
		}
	}
