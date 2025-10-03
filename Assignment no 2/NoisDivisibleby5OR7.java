// 6.	Write a program to check whether given number is divisible by 5 or 7? 


import java.util.Scanner;
public class NoisDivisibleby5OR7 {
    public static void main(String[] args)
     {
       int no;
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a No :");
	no=sc.nextInt();
	if((no%5==0) || (no%7==0))
	    System.out.println("No is divisible by 5 or 7");
        else
	    System.out.println("No is Not divisible by  or 7");
      }
    }