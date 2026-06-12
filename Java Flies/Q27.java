import java.util.*;
	class Q27{
		public static void main(String args[]){
			
			System.out.println("Enter 1st number = ");
			Scanner input = new Scanner(System.in);
			int x = input.nextInt();
			
			System.out.println("Enter 2nd number = ");
			int y = input.nextInt();
			
			System.out.println("Enter 3rd number = ");
			int z = input.nextInt();
			
			if((x < y ) & (y < z)){
			System.out.println("Increasing ");}
			else if ((x > y) & (y > z)){
			System.out.println("decreasing ");}
			else {
			System.out.println("Neither increasing nor decreasing order ");}
			}
			
		}

