import java.util.*;
	class Q26{
		public static void main(String args[]){
			
			System.out.println("Enter selling price = ");
			Scanner input = new Scanner(System.in);
			double x = input.nextDouble();
			
			System.out.println("Enter Cost of Product = ");
			double y = input.nextDouble();
			
			double z = x - y;
			if(z > 0){
			System.out.println("Profit ");}
			else if(z < 0){ 
			System.out.println("Loss ");}
			else if (z == 0){
			System.out.println("No profit No Loss ");}
			}
			
		}
