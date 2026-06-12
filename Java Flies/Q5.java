import java.util.*;
	class Q5{
		public static void main(String args[]){
			Scanner input = new Scanner(System.in);
		
			System.out.println("Enter the Unit Price ? ");
			int x = input.nextInt();
			
			System.out.println("Enter the Amount ? ");
			int y = input.nextInt();
			
			int total = x * y;
			
			System.out.println();
			if(total > 500){
			int dis = (total * 5) / 100;
			
			int new_price = total - dis;
			
			System.out.println("Total Current price is " + total);
			System.out.println("Total Discount is " + dis);
			System.out.println("New total Price = " + new_price );
			}
			else { 
			System.out.println("No discount given");
			System.out.println("Total price is " + total);
			
			}
		}
	}
