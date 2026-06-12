import java.util.*;
	class Q3{
		public static void main(String args[]){
			Scanner input = new Scanner(System.in);
		
			System.out.println("Enter the Marks of Physics ? ");
			int x = input.nextInt();
			
			System.out.println("Enter the Marks of Chemistry ? ");
			int y = input.nextInt();
			
			System.out.println("Enter the Marks of Maths ? ");
			int z = input.nextInt();
			
			int total = x + y + z;
			int avg = (total / 3); 
			
			System.out.println();
			if(avg > 75){
			
			System.out.println("Pass");
			System.out.println("The Total Marks is " +  total);
			System.out.println("The Average Marks is " +  avg);
			}
			else { 
			System.out.println("Fail");
			
			System.out.println("The Total Marks is " +  total);
			System.out.println("The Average Marks is " +  avg);
			}
		}
	}

