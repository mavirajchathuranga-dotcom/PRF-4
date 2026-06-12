
import java.util.*;
	class Q2{
		public static void main(String args[]){
			Scanner input = new Scanner(System.in);
		
			System.out.println("Enter the number ? ");
			int x = input.nextInt();
			
			System.out.println();
			if(x < 0){
			int z;
			z = (x * -1);
			System.out.println("The absolute number is " +  z);
			}
			else { 
			System.out.println("The absolute number is " +  x);
			}
		}
	}
