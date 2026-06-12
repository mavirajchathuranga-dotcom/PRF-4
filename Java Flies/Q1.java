import java.util.*;
	class Q1{
		public static void main(String args[]){
			Scanner input = new Scanner(System.in);
		
			System.out.println("Enter your first number ? ");
			int x = input.nextInt();
			
			System.out.println("Enter your second number ? ");
			int y = input.nextInt();
			
			System.out.println();
			if(x > y){
			int z;
			z = x + y;
			System.out.println(z);
			}
			else { 
			System.out.println("x = " + x + ",  y = " + y);
			}
		}
	}

