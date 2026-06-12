import java.util.*;
	class Q25{
		public static void main(String args[]){
			
			System.out.println("Enter the 1st Value = ");
			Scanner input = new Scanner(System.in);
			int x = input.nextInt();
			
			System.out.println("Enter the 2nd Value = ");
			int y = input.nextInt();
			
			System.out.println("Enter the 3rd Value = ");
			int z = input.nextInt();
			
			if (x > y || y > z || x > z || z > y || z > x) {
				System.out.println("True");
			}
			else if (x == y && y ==z ){
				System.out.println("false");
			}
			
		}
	}
