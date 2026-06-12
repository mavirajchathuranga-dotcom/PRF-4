import java.util.*;
	class Q21{
		public static void main(String args[]){
			
			System.out.println("Enter the 1st Value = ");
			Scanner input = new Scanner(System.in);
			int x = input.nextInt();
			
			System.out.println("Enter the 2nd Value = ");
			int y = input.nextInt();
			
			int z;
			z = (x < 0) ? (x * -1) : x;
			
			int a;
			a = (y < 0 ) ? (y * -1) : y;
			
			int b;
			b =( z - a );
			
			int c;
			c = (b < 0 ) ? (b * -1) : b;
			
			System.out.println("The absolute difference is " +  b);
		}
	}
