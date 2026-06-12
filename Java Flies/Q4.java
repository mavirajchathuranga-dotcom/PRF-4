import java.util.*;
	class Q4{
		public static void main(String args[]){
			Scanner input = new Scanner(System.in);
		
			System.out.println("Enter the Unit Price ? ");
			int x = input.nextInt();
			
			System.out.println("Enter the Amount ? ");
			int y = input.nextInt();
			
			int total = x * y;
			
			System.out.println();
			if(total > 1500){
			
			System.out.println("You are entitled to the super draw.");
			System.out.println("Total price is " + total);
			}
			else { 
			System.out.println("try Again");
			System.out.println("Total price is " + total);
			
			}
		}
	}

