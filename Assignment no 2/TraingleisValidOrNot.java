// 10.	Accept three sides of triangle as input, and print whether the triangle is valid or not. 
// (Hint: The triangle is valid if the sum of each of the two sides is greater than the third side). 

import java.util.Scanner;
public class TraingleisValidOrNot{
public static void main(String[] args){
     float a,b,c;
     Scanner sc = new Scanner(System.in);
     System.out.println("Enter first side of triangle :");
     a=sc.nextFloat();
     System.out.println("Enter Second side of triangle :");
     b=sc.nextFloat();
     System.out.println("Enter Third side of triangle :");
     c=sc.nextFloat();

     if((a+b>c)&&(a+c>b)&&(c+b>a))
	System.out.println("Traingle is valid");
     else
	System.out.println("Traingle is not valid");
   }
}