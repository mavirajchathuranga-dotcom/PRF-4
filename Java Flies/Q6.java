import java.util.*;
	class Q6{
		public static void main(String args[]){
			Scanner input = new Scanner(System.in);
		
			System.out.println("Enter 1st Number ? ");
			int x = input.nextInt();
			
			System.out.println("Enter 2nd Number ? ");
			int y = input.nextInt();
			
			System.out.println("Enter 3rd Number ? ");
			int z = input.nextInt();
			
			
			int max = x;
			if (max < y){
				max = y ;}
			if (max < z){
				max = z;}
			System.out.println("The Maximum value is " + max);
			
		}
	}

