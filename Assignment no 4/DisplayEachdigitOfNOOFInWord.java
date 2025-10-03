//28.	Write a program which accepts a number and display each digit of number in words. 


import java.util.Scanner;
public class DisplayEachdigitOfNOOFInWord{
   public static void main(String[] args){
	int n,s=0,r,no;
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter a No :");
	n=sc.nextInt();

	While(n>0){
	   r=n%10;
	   s=s*10+r;
	   n=n/10;
	}
	no=s;
	while(no>0){
	   r=no%10;
	   switch(r){
	   case 0->System.out.println("Zero");
	   case 1->System.out.println("One");
 	   case 2->System.out.println("Two");
	   case 3->System.out.println("Three");
	   case 4->System.out.println("Four");
	   case 5->System.out.println("Five");
	   case 6->System.out.println("Six");
	   case 7->System.out.println("Seven");
	   case 8->System.out.println("Eight");
	   case 9->System.out.println("Nine");
	}
	no=no/10;
     }
   }
}



	   