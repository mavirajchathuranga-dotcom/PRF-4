import java.util.*;
	class Q29{
		public static void main(String args[]){
			
			Scanner input = new Scanner(System.in);
			System.out.println("Enter the 1st Value = ");
			int x = input.nextInt();
			
			System.out.println("Enter the 2nd Value = ");
			int y = input.nextInt();
			
			
			if ((x > 0 && y > 0) || (x < 0 && y < 0)) {
            System.out.println("true");
        } else {
            System.out.println("false");
        }
			
		}
	}
